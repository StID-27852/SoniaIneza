package s27852.q4;

import java.util.Scanner;
import java.util.regex.Pattern;

/*
 Question 4 — Hotel Reservation System
 Single-file implementation with 10 classes, constructor validations,
 Scanner input and final computation generateBill() = roomCharge + serviceCharge.
 All printed output is concatenated with Student ID: 27852
*/

// ---------------------- Custom Exception ----------------------
class HotelDataException extends Exception {
    public HotelDataException(String message) { super(message); }
}

// ---------------------- 1) Entity -----------------------------
class Entity {
    private int id;
    private String createdDate;
    private String updatedDate;

    public Entity(int id, String createdDate, String updatedDate) throws HotelDataException {
        if (id <= 0) throw new HotelDataException("id must be > 0");
        if (createdDate == null || createdDate.trim().isEmpty())
            throw new HotelDataException("createdDate cannot be empty");
        if (updatedDate == null || updatedDate.trim().isEmpty())
            throw new HotelDataException("updatedDate cannot be empty");
        this.id = id;
        this.createdDate = createdDate.trim();
        this.updatedDate = updatedDate.trim();
    }

    public int getId() { return id; }
    public String getCreatedDate() { return createdDate; }
    public String getUpdatedDate() { return updatedDate; }
}

// ---------------------- 2) Hotel ------------------------------
class Hotel extends Entity {
    private String hotelName;
    private String address;
    private String phoneNumber;
    private String email;

    private static final Pattern PHONE = Pattern.compile("\\d{10}");
    private static final Pattern EMAIL = Pattern.compile("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$");

    public Hotel(int id, String createdDate, String updatedDate,
                 String hotelName, String address, String phoneNumber, String email)
            throws HotelDataException {
        super(id, createdDate, updatedDate);

        if (hotelName == null || hotelName.trim().isEmpty())
            throw new HotelDataException("hotelName cannot be empty");
        if (address == null || address.trim().isEmpty())
            throw new HotelDataException("address cannot be empty");
        if (phoneNumber == null || !PHONE.matcher(phoneNumber.trim()).matches())
            throw new HotelDataException("phoneNumber must be 10 digits");
        if (email == null || !EMAIL.matcher(email.trim()).matches())
            throw new HotelDataException("invalid email");

        this.hotelName = hotelName.trim();
        this.address = address.trim();
        this.phoneNumber = phoneNumber.trim();
        this.email = email.trim();
    }

    public String getHotelName() { return hotelName; }
    public String getAddress() { return address; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getEmail() { return email; }
}

// ---------------------- 3) Room --------------------------------
class Room extends Hotel {
    private String roomNumber;
    private String roomType;
    private double pricePerNight;

    public Room(int id, String createdDate, String updatedDate,
                String hotelName, String address, String phoneNumber, String email,
                String roomNumber, String roomType, double pricePerNight) throws HotelDataException {
        super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email);

        if (roomNumber == null || roomNumber.trim().isEmpty())
            throw new HotelDataException("roomNumber cannot be empty");
        if (roomType == null || roomType.trim().isEmpty())
            throw new HotelDataException("roomType cannot be empty");
        if (pricePerNight <= 0)
            throw new HotelDataException("pricePerNight must be > 0");

        this.roomNumber = roomNumber.trim();
        this.roomType = roomType.trim();
        this.pricePerNight = pricePerNight;
    }

    public String getRoomNumber() { return roomNumber; }
    public String getRoomType() { return roomType; }
    public double getPricePerNight() { return pricePerNight; }
}

// ---------------------- 4) Customer ----------------------------
class Customer extends Room {
    private String customerName;
    private String customerEmail;
    private String contactNumber;

    private static final Pattern PHONE = Pattern.compile("\\d{10}");
    private static final Pattern EMAIL = Pattern.compile("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$");

    public Customer(int id, String createdDate, String updatedDate,
                    String hotelName, String address, String phoneNumber, String email,
                    String roomNumber, String roomType, double pricePerNight,
                    String customerName, String customerEmail, String contactNumber)
            throws HotelDataException {
        super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email, roomNumber, roomType, pricePerNight);

        if (customerName == null || customerName.trim().isEmpty())
            throw new HotelDataException("customerName cannot be empty");
        if (customerEmail == null || !EMAIL.matcher(customerEmail.trim()).matches())
            throw new HotelDataException("invalid customerEmail");
        if (contactNumber == null || !PHONE.matcher(contactNumber.trim()).matches())
            throw new HotelDataException("contactNumber must be 10 digits");

        this.customerName = customerName.trim();
        this.customerEmail = customerEmail.trim();
        this.contactNumber = contactNumber.trim();
    }

    public String getCustomerName() { return customerName; }
    public String getCustomerEmail() { return customerEmail; }
    public String getContactNumber() { return contactNumber; }
}

// ---------------------- 5) Booking -----------------------------
class Booking extends Customer {
    private String bookingDate;
    private String checkInDate;
    private String checkOutDate;

    public Booking(int id, String createdDate, String updatedDate,
                   String hotelName, String address, String phoneNumber, String email,
                   String roomNumber, String roomType, double pricePerNight,
                   String customerName, String customerEmail, String contactNumber,
                   String bookingDate, String checkInDate, String checkOutDate)
            throws HotelDataException {
        super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email,
                roomNumber, roomType, pricePerNight, customerName, customerEmail, contactNumber);

        if (bookingDate == null || bookingDate.trim().isEmpty())
            throw new HotelDataException("bookingDate cannot be empty");
        if (checkInDate == null || checkInDate.trim().isEmpty())
            throw new HotelDataException("checkInDate cannot be empty");
        if (checkOutDate == null || checkOutDate.trim().isEmpty())
            throw new HotelDataException("checkOutDate cannot be empty");

        this.bookingDate = bookingDate.trim();
        this.checkInDate = checkInDate.trim();
        this.checkOutDate = checkOutDate.trim();
    }

    public String getBookingDate() { return bookingDate; }
    public String getCheckInDate() { return checkInDate; }
    public String getCheckOutDate() { return checkOutDate; }
}

// ---------------------- 6) Service -----------------------------
class Service extends Booking {
    private String serviceName;
    private double serviceCost;

    public Service(int id, String createdDate, String updatedDate,
                   String hotelName, String address, String phoneNumber, String email,
                   String roomNumber, String roomType, double pricePerNight,
                   String customerName, String customerEmail, String contactNumber,
                   String bookingDate, String checkInDate, String checkOutDate,
                   String serviceName, double serviceCost)
            throws HotelDataException {
        super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email,
                roomNumber, roomType, pricePerNight, customerName, customerEmail, contactNumber,
                bookingDate, checkInDate, checkOutDate);

        if (serviceName == null || serviceName.trim().isEmpty())
            throw new HotelDataException("serviceName cannot be empty");
        if (serviceCost <= 0)
            throw new HotelDataException("serviceCost must be > 0");

        this.serviceName = serviceName.trim();
        this.serviceCost = serviceCost;
    }

    public String getServiceName() { return serviceName; }
    public double getServiceCost() { return serviceCost; }
}

// ---------------------- 7) Payment -----------------------------
class Payment extends Service {
    private String paymentMethod;
    private String paymentDate;

    public Payment(int id, String createdDate, String updatedDate,
                   String hotelName, String address, String phoneNumber, String email,
                   String roomNumber, String roomType, double pricePerNight,
                   String customerName, String customerEmail, String contactNumber,
                   String bookingDate, String checkInDate, String checkOutDate,
                   String serviceName, double serviceCost,
                   String paymentMethod, String paymentDate)
            throws HotelDataException {
        super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email,
                roomNumber, roomType, pricePerNight, customerName, customerEmail, contactNumber,
                bookingDate, checkInDate, checkOutDate, serviceName, serviceCost);

        if (paymentMethod == null || paymentMethod.trim().isEmpty())
            throw new HotelDataException("paymentMethod cannot be empty");
        if (paymentDate == null || paymentDate.trim().isEmpty())
            throw new HotelDataException("paymentDate cannot be empty");

        this.paymentMethod = paymentMethod.trim();
        this.paymentDate = paymentDate.trim();
    }

    public String getPaymentMethod() { return paymentMethod; }
    public String getPaymentDate() { return paymentDate; }
}

// ---------------------- 8) Bill --------------------------------
class Bill extends Payment {
    private double roomCharge;
    private double serviceCharge;
    private double totalBill; // computed later

    public Bill(int id, String createdDate, String updatedDate,
                String hotelName, String address, String phoneNumber, String email,
                String roomNumber, String roomType, double pricePerNight,
                String customerName, String customerEmail, String contactNumber,
                String bookingDate, String checkInDate, String checkOutDate,
                String serviceName, double serviceCost,
                String paymentMethod, String paymentDate,
                double roomCharge, double serviceCharge) throws HotelDataException {

        super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email,
                roomNumber, roomType, pricePerNight, customerName, customerEmail, contactNumber,
                bookingDate, checkInDate, checkOutDate, serviceName, serviceCost,
                paymentMethod, paymentDate);

        if (roomCharge <= 0) throw new HotelDataException("roomCharge must be > 0");
        if (serviceCharge < 0) throw new HotelDataException("serviceCharge must be >= 0");

        this.roomCharge = roomCharge;
        this.serviceCharge = serviceCharge;
        this.totalBill = 0.0;
    }

    public double getRoomCharge() { return roomCharge; }
    public double getServiceCharge() { return serviceCharge; }
    public double getTotalBill() { return totalBill; }

    protected void setTotalBill(double total) throws HotelDataException {
        if (total <= 0) throw new HotelDataException("totalBill must be > 0");
        this.totalBill = total;
    }
}

// ---------------------- 9) Feedback ----------------------------
class Feedback extends Bill {
    private int rating; // 1..5
    private String comments;

    public Feedback(int id, String createdDate, String updatedDate,
                    String hotelName, String address, String phoneNumber, String email,
                    String roomNumber, String roomType, double pricePerNight,
                    String customerName, String customerEmail, String contactNumber,
                    String bookingDate, String checkInDate, String checkOutDate,
                    String serviceName, double serviceCost,
                    String paymentMethod, String paymentDate,
                    double roomCharge, double serviceCharge,
                    int rating, String comments) throws HotelDataException {

        super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email,
                roomNumber, roomType, pricePerNight, customerName, customerEmail, contactNumber,
                bookingDate, checkInDate, checkOutDate, serviceName, serviceCost,
                paymentMethod, paymentDate, roomCharge, serviceCharge);

        if (rating < 1 || rating > 5) throw new HotelDataException("rating must be between 1 and 5");
        if (comments == null) comments = ""; // allow empty comments

        this.rating = rating;
        this.comments = comments.trim();
    }

    public int getRating() { return rating; }
    public String getComments() { return comments; }
}

// ---------------------- 10) ReservationRecord (final) ----------
final class ReservationRecord extends Feedback {
    public ReservationRecord(int id, String createdDate, String updatedDate,
                             String hotelName, String address, String phoneNumber, String email,
                             String roomNumber, String roomType, double pricePerNight,
                             String customerName, String customerEmail, String contactNumber,
                             String bookingDate, String checkInDate, String checkOutDate,
                             String serviceName, double serviceCost,
                             String paymentMethod, String paymentDate,
                             double roomCharge, double serviceCharge,
                             int rating, String comments) throws HotelDataException {

        super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email,
                roomNumber, roomType, pricePerNight, customerName, customerEmail, contactNumber,
                bookingDate, checkInDate, checkOutDate, serviceName, serviceCost,
                paymentMethod, paymentDate, roomCharge, serviceCharge, rating, comments);
    }

    // generateBill() = roomCharge + serviceCharge
    public double generateBill() throws HotelDataException {
        double total = getRoomCharge() + getServiceCharge();
        setTotalBill(total);
        return total;
    }

    public void printSummary(String studentId) {
        System.out.println("\n----- RESERVATION SUMMARY -----");
        System.out.println("Hotel: " + getHotelName() + " | Address: " + getAddress());
        System.out.println("Room: " + getRoomNumber() + " | Type: " + getRoomType());
        System.out.println("Customer: " + getCustomerName() + " | Contact: " + getContactNumber());
        System.out.println("Booking: " + getBookingDate() + " | Check-in: " + getCheckInDate() + " | Check-out: " + getCheckOutDate());
        System.out.println("Service: " + getServiceName() + " | Service Cost: " + String.format("%.2f", getServiceCost()));
        System.out.println("Payment Method: " + getPaymentMethod() + " | Payment Date: " + getPaymentDate());
        System.out.printf("Room Charge: %.2f\n", getRoomCharge());
        System.out.printf("Service Charge: %.2f\n", getServiceCharge());
        System.out.printf("Total Bill: %.2f | Student ID: %s\n", getTotalBill(), studentId);
        System.out.println("Feedback Rating: " + getRating() + " | Comments: " + getComments());
        System.out.println("-------------------------------");
    }
}

// ---------------------- MAIN CLASS -----------------------------
public class HotelMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final String STUDENT_ID = "27852";

        try {
            // Entity & Hotel
            System.out.print("Enter Entity ID (int > 0): ");
            int id = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Enter Created Date (e.g. 2025-11-19): ");
            String createdDate = sc.nextLine();

            System.out.print("Enter Updated Date (e.g. 2025-11-19): ");
            String updatedDate = sc.nextLine();

            System.out.print("Enter Hotel Name: ");
            String hotelName = sc.nextLine();

            System.out.print("Enter Hotel Address: ");
            String address = sc.nextLine();

            System.out.print("Enter Hotel Phone (10 digits): ");
            String hotelPhone = sc.nextLine();

            System.out.print("Enter Hotel Email: ");
            String hotelEmail = sc.nextLine();

            // Room
            System.out.print("Enter Room Number: ");
            String roomNumber = sc.nextLine();

            System.out.print("Enter Room Type: ");
            String roomType = sc.nextLine();

            System.out.print("Enter Price Per Night (double > 0): ");
            double pricePerNight = Double.parseDouble(sc.nextLine().trim());

            // Customer
            System.out.print("Enter Customer Name: ");
            String customerName = sc.nextLine();

            System.out.print("Enter Customer Email: ");
            String customerEmail = sc.nextLine();

            System.out.print("Enter Customer Contact Number (10 digits): ");
            String contactNumber = sc.nextLine();

            // Booking
            System.out.print("Enter Booking Date: ");
            String bookingDate = sc.nextLine();

            System.out.print("Enter Check-in Date: ");
            String checkInDate = sc.nextLine();

            System.out.print("Enter Check-out Date: ");
            String checkOutDate = sc.nextLine();

            // Service
            System.out.print("Enter Service Name (or 'None'): ");
            String serviceName = sc.nextLine();

            System.out.print("Enter Service Cost (double >= 0): ");
            double serviceCost = Double.parseDouble(sc.nextLine().trim());

            // Payment
            System.out.print("Enter Payment Method: ");
            String paymentMethod = sc.nextLine();

            System.out.print("Enter Payment Date: ");
            String paymentDate = sc.nextLine();

            // Bill parts
            // For simplicity roomCharge could be pricePerNight (or computed by nights), but the PDF requires roomCharge > 0.
            System.out.print("Enter Room Charge (double > 0): ");
            double roomCharge = Double.parseDouble(sc.nextLine().trim());

            System.out.print("Enter Service Charge (double >= 0): ");
            double serviceCharge = Double.parseDouble(sc.nextLine().trim());

            // Feedback
            System.out.print("Enter Rating (1-5): ");
            int rating = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Enter Comments (optional): ");
            String comments = sc.nextLine();

            // Construct reservation record (validations inside constructors)
            ReservationRecord reservation = new ReservationRecord(
                    id, createdDate, updatedDate,
                    hotelName, address, hotelPhone, hotelEmail,
                    roomNumber, roomType, pricePerNight,
                    customerName, customerEmail, contactNumber,
                    bookingDate, checkInDate, checkOutDate,
                    serviceName, serviceCost,
                    paymentMethod, paymentDate,
                    roomCharge, serviceCharge,
                    rating, comments
            );

            // compute total and print
            reservation.generateBill();
            System.out.println();
            reservation.printSummary(STUDENT_ID);

        } catch (HotelDataException hde) {
            System.out.println("Validation error: " + hde.getMessage() + " | Student ID: 27852");
        } catch (NumberFormatException nfe) {
            System.out.println("Input parse error: Please enter numeric values where required. " + nfe.getMessage() + " | Student ID: 27852");
        } catch (Exception ex) {
            System.out.println("Unexpected error: " + ex.getMessage() + " | Student ID: 27852");
            ex.printStackTrace();
        } finally {
            sc.close();
        }
    }
}
