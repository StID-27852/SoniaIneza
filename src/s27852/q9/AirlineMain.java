package s27852.q9;

import java.util.Scanner;
import java.util.regex.Pattern;

/*
 QUESTION 9 — Airline Ticketing System
 Entity → Airline → Flight → Passenger → Ticket → Seat → BoardingPass → Luggage → Payment → TicketRecord (final)

 Final computation required:
    totalCost = ticketPrice + luggageFee

 All output MUST include Student ID: 27852
*/

// ---------------- CUSTOM EXCEPTION ----------------
class AirlineDataException extends Exception {
    public AirlineDataException(String msg) { super(msg); }
}

// ---------------- 1) ENTITY ------------------------
class Entity {
    private int id;
    private String createdDate;
    private String updatedDate;

    public Entity(int id, String createdDate, String updatedDate) throws AirlineDataException {
        if (id <= 0) throw new AirlineDataException("ID must be > 0");
        if (createdDate == null || createdDate.isEmpty()) throw new AirlineDataException("createdDate required");
        if (updatedDate == null || updatedDate.isEmpty()) throw new AirlineDataException("updatedDate required");
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    public int getId() { return id; }
}

// ---------------- 2) AIRLINE -----------------------
class Airline extends Entity {
    private String airlineName;
    private String airlineCode;

    public Airline(int id, String createdDate, String updatedDate,
                   String airlineName, String airlineCode)
            throws AirlineDataException {
        super(id, createdDate, updatedDate);
        if (airlineName == null || airlineName.isEmpty()) throw new AirlineDataException("airlineName required");
        if (airlineCode == null || airlineCode.isEmpty()) throw new AirlineDataException("airlineCode required");
        this.airlineName = airlineName;
        this.airlineCode = airlineCode;
    }

    public String getAirlineName() { return airlineName; }
    public String getAirlineCode() { return airlineCode; }
}

// ---------------- 3) FLIGHT ------------------------
class Flight extends Airline {
    private String flightNumber;
    private String departure;
    private String arrival;

    public Flight(int id, String createdDate, String updatedDate,
                  String airlineName, String airlineCode,
                  String flightNumber, String departure, String arrival)
            throws AirlineDataException {
        super(id, createdDate, updatedDate, airlineName, airlineCode);
        if (flightNumber == null || flightNumber.isEmpty()) throw new AirlineDataException("flightNumber required");
        if (departure == null || departure.isEmpty()) throw new AirlineDataException("departure required");
        if (arrival == null || arrival.isEmpty()) throw new AirlineDataException("arrival required");
        this.flightNumber = flightNumber;
        this.departure = departure;
        this.arrival = arrival;
    }

    public String getFlightNumber() { return flightNumber; }
    public String getDeparture() { return departure; }
    public String getArrival() { return arrival; }
}

// ---------------- 4) PASSENGER ---------------------
class Passenger extends Flight {
    private String passengerName;
    private String passportNumber;

    public Passenger(int id, String createdDate, String updatedDate,
                     String airlineName, String airlineCode,
                     String flightNumber, String departure, String arrival,
                     String passengerName, String passportNumber)
            throws AirlineDataException {
        super(id, createdDate, updatedDate, airlineName, airlineCode,
                flightNumber, departure, arrival);
        if (passengerName == null || passengerName.isEmpty())
            throw new AirlineDataException("passengerName required");
        if (passportNumber == null || passportNumber.isEmpty())
            throw new AirlineDataException("passportNumber required");
        this.passengerName = passengerName;
        this.passportNumber = passportNumber;
    }

    public String getPassengerName() { return passengerName; }
    public String getPassportNumber() { return passportNumber; }
}

// ---------------- 5) TICKET ------------------------
class Ticket extends Passenger {
    private double ticketPrice; // > 0

    public Ticket(int id, String createdDate, String updatedDate,
                  String airlineName, String airlineCode,
                  String flightNumber, String departure, String arrival,
                  String passengerName, String passportNumber,
                  double ticketPrice)
            throws AirlineDataException {
        super(id, createdDate, updatedDate, airlineName, airlineCode,
                flightNumber, departure, arrival, passengerName, passportNumber);
        if (ticketPrice <= 0) throw new AirlineDataException("ticketPrice must be > 0");
        this.ticketPrice = ticketPrice;
    }

    public double getTicketPrice() { return ticketPrice; }
}

// ---------------- 6) SEAT ---------------------------
class Seat extends Ticket {
    private String seatNumber;
    private String seatClass; // economy / business / first

    public Seat(int id, String createdDate, String updatedDate,
                String airlineName, String airlineCode,
                String flightNumber, String departure, String arrival,
                String passengerName, String passportNumber,
                double ticketPrice,
                String seatNumber, String seatClass)
            throws AirlineDataException {
        super(id, createdDate, updatedDate, airlineName, airlineCode,
                flightNumber, departure, arrival, passengerName, passportNumber,
                ticketPrice);
        if (seatNumber == null || seatNumber.isEmpty()) throw new AirlineDataException("seatNumber required");
        if (seatClass == null || seatClass.isEmpty()) throw new AirlineDataException("seatClass required");
        this.seatNumber = seatNumber;
        this.seatClass = seatClass;
    }

    public String getSeatNumber() { return seatNumber; }
    public String getSeatClass() { return seatClass; }
}

// ---------------- 7) BOARDING PASS ------------------
class BoardingPass extends Seat {
    private String boardingTime;

    public BoardingPass(int id, String createdDate, String updatedDate,
                        String airlineName, String airlineCode,
                        String flightNumber, String departure, String arrival,
                        String passengerName, String passportNumber,
                        double ticketPrice,
                        String seatNumber, String seatClass,
                        String boardingTime)
            throws AirlineDataException {
        super(id, createdDate, updatedDate, airlineName, airlineCode,
                flightNumber, departure, arrival, passengerName, passportNumber,
                ticketPrice, seatNumber, seatClass);
        if (boardingTime == null || boardingTime.isEmpty())
            throw new AirlineDataException("boardingTime required");
        this.boardingTime = boardingTime;
    }

    public String getBoardingTime() { return boardingTime; }
}

// ---------------- 8) LUGGAGE ------------------------
class Luggage extends BoardingPass {
    private double luggageWeight; // >= 0
    private double luggageFee;    // >= 0

    public Luggage(int id, String createdDate, String updatedDate,
                   String airlineName, String airlineCode,
                   String flightNumber, String departure, String arrival,
                   String passengerName, String passportNumber,
                   double ticketPrice,
                   String seatNumber, String seatClass,
                   String boardingTime,
                   double luggageWeight, double luggageFee)
            throws AirlineDataException {
        super(id, createdDate, updatedDate, airlineName, airlineCode,
                flightNumber, departure, arrival, passengerName, passportNumber,
                ticketPrice, seatNumber, seatClass, boardingTime);
        if (luggageWeight < 0) throw new AirlineDataException("luggageWeight must be >= 0");
        if (luggageFee < 0) throw new AirlineDataException("luggageFee must be >= 0");
        this.luggageWeight = luggageWeight;
        this.luggageFee = luggageFee;
    }

    public double getLuggageWeight() { return luggageWeight; }
    public double getLuggageFee() { return luggageFee; }
}

// ---------------- 9) PAYMENT ------------------------
class Payment extends Luggage {
    private String paymentMethod;

    public Payment(int id, String createdDate, String updatedDate,
                   String airlineName, String airlineCode,
                   String flightNumber, String departure, String arrival,
                   String passengerName, String passportNumber,
                   double ticketPrice,
                   String seatNumber, String seatClass,
                   String boardingTime,
                   double luggageWeight, double luggageFee,
                   String paymentMethod)
            throws AirlineDataException {
        super(id, createdDate, updatedDate, airlineName, airlineCode,
                flightNumber, departure, arrival, passengerName, passportNumber,
                ticketPrice, seatNumber, seatClass, boardingTime,
                luggageWeight, luggageFee);
        if (paymentMethod == null || paymentMethod.isEmpty())
            throw new AirlineDataException("paymentMethod required");
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentMethod() { return paymentMethod; }
}

// ---------------- 10) FINAL CLASS --------------------
final class TicketRecord extends Payment {

    private double totalCost;

    public TicketRecord(int id, String createdDate, String updatedDate,
                        String airlineName, String airlineCode,
                        String flightNumber, String departure, String arrival,
                        String passengerName, String passportNumber,
                        double ticketPrice,
                        String seatNumber, String seatClass,
                        String boardingTime,
                        double luggageWeight, double luggageFee,
                        String paymentMethod)
            throws AirlineDataException {

        super(id, createdDate, updatedDate, airlineName, airlineCode,
                flightNumber, departure, arrival, passengerName, passportNumber,
                ticketPrice, seatNumber, seatClass,
                boardingTime, luggageWeight, luggageFee, paymentMethod);

        this.totalCost = 0.0;
    }

    // final computation
    public double generateTotalCost() throws AirlineDataException {
        double total = getTicketPrice() + getLuggageFee();
        if (total <= 0) throw new AirlineDataException("Total cost must be > 0");
        this.totalCost = total;
        return total;
    }

    public double getTotalCost() { return totalCost; }

    public void printSummary(String sid) {
        System.out.println("\n----- AIRLINE TICKET SUMMARY -----");
        System.out.println("Airline: " + getAirlineName() + " (" + getAirlineCode() + ")");
        System.out.println("Flight: " + getFlightNumber() +
                " | From: " + getDeparture() +
                " | To: " + getArrival());
        System.out.println("Passenger: " + getPassengerName() +
                " | Passport: " + getPassportNumber());
        System.out.println("Seat: " + getSeatNumber() + " | Class: " + getSeatClass());
        System.out.printf("Ticket Price: %.2f\n", getTicketPrice());
        System.out.printf("Luggage Fee: %.2f\n", getLuggageFee());
        System.out.printf("Total Cost: %.2f | Student ID: %s\n", getTotalCost(), sid);
        System.out.println("-----------------------------------");
    }
}

// ----------------------- MAIN -------------------------
public class AirlineMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final String SID = "27852";

        try {
            // ENTITY
            System.out.print("Enter Entity ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Created Date: ");
            String created = sc.nextLine();

            System.out.print("Enter Updated Date: ");
            String updated = sc.nextLine();

            // AIRLINE
            System.out.print("Enter Airline Name: ");
            String aname = sc.nextLine();

            System.out.print("Enter Airline Code: ");
            String acode = sc.nextLine();

            // FLIGHT
            System.out.print("Enter Flight Number: ");
            String fnum = sc.nextLine();

            System.out.print("Enter Departure Location: ");
            String dep = sc.nextLine();

            System.out.print("Enter Arrival Location: ");
            String arr = sc.nextLine();

            // PASSENGER
            System.out.print("Enter Passenger Name: ");
            String pname = sc.nextLine();

            System.out.print("Enter Passport Number: ");
            String passport = sc.nextLine();

            // TICKET
            System.out.print("Enter Ticket Price: ");
            double price = Double.parseDouble(sc.nextLine());

            // SEAT
            System.out.print("Enter Seat Number: ");
            String seatNum = sc.nextLine();

            System.out.print("Enter Seat Class: ");
            String seatClass = sc.nextLine();

            // BOARDING PASS
            System.out.print("Enter Boarding Time: ");
            String btime = sc.nextLine();

            // LUGGAGE
            System.out.print("Enter Luggage Weight: ");
            double lweight = Double.parseDouble(sc.nextLine());

            System.out.print("Enter Luggage Fee: ");
            double lfee = Double.parseDouble(sc.nextLine());

            // PAYMENT
            System.out.print("Enter Payment Method: ");
            String payMethod = sc.nextLine();

            // FINAL OBJECT
            TicketRecord record = new TicketRecord(
                    id, created, updated,
                    aname, acode,
                    fnum, dep, arr,
                    pname, passport,
                    price,
                    seatNum, seatClass,
                    btime,
                    lweight, lfee,
                    payMethod
            );

            // COMPUTE TOTAL
            record.generateTotalCost();
            record.printSummary(SID);

        } catch (AirlineDataException ade) {
            System.out.println("Validation error: " + ade.getMessage() + " | Student ID: 27852");
        } catch (Exception ex) {
            System.out.println("Unexpected error: " + ex.getMessage() + " | Student ID: 27852");
        }

        sc.close();
    }
}
