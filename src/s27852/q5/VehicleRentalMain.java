package s27852.q5;

import java.util.Scanner;

// ----------------------- CUSTOM EXCEPTION ------------------------
class RentalDataException extends Exception {
    public RentalDataException(String msg) {
        super(msg);
    }
}

// ----------------------- 1) ENTITY -------------------------------
class Entity {
    private int id;
    private String createdDate;
    private String updatedDate;

    public Entity(int id, String created, String updated) throws RentalDataException {
        if (id <= 0) throw new RentalDataException("ID must be > 0");
        if (created == null || created.isEmpty()) throw new RentalDataException("Created date required");
        if (updated == null || updated.isEmpty()) throw new RentalDataException("Updated date required");

        this.id = id;
        this.createdDate = created;
        this.updatedDate = updated;
    }

    public int getId() { return id; }
    public String getCreatedDate() { return createdDate; }
    public String getUpdatedDate() { return updatedDate; }
}

// ----------------------- 2) COMPANY ------------------------------
class Company extends Entity {
    private String companyName;
    private String location;

    public Company(int id, String created, String updated,
                   String companyName, String location)
            throws RentalDataException {

        super(id, created, updated);

        if (companyName == null || companyName.isEmpty())
            throw new RentalDataException("Company name required");
        if (location == null || location.isEmpty())
            throw new RentalDataException("Location required");

        this.companyName = companyName;
        this.location = location;
    }

    public String getCompanyName() { return companyName; }
    public String getLocation() { return location; }
}

// ----------------------- 3) BRANCH ------------------------------
class Branch extends Company {
    private String branchName;

    public Branch(int id, String created, String updated,
                  String companyName, String location,
                  String branchName)
            throws RentalDataException {

        super(id, created, updated, companyName, location);

        if (branchName == null || branchName.isEmpty())
            throw new RentalDataException("Branch name required");

        this.branchName = branchName;
    }

    public String getBranchName() { return branchName; }
}

// ----------------------- 4) VEHICLE ------------------------------
class Vehicle extends Branch {
    private String vehicleType;
    private String plateNumber;

    public Vehicle(int id, String created, String updated,
                   String companyName, String location,
                   String branchName,
                   String vehicleType, String plateNumber)
            throws RentalDataException {

        super(id, created, updated, companyName, location, branchName);

        if (vehicleType == null || vehicleType.isEmpty())
            throw new RentalDataException("Vehicle type required");
        if (plateNumber == null || plateNumber.isEmpty())
            throw new RentalDataException("Plate number required");

        this.vehicleType = vehicleType;
        this.plateNumber = plateNumber;
    }

    public String getVehicleType() { return vehicleType; }
    public String getPlateNumber() { return plateNumber; }
}

// ----------------------- 5) CUSTOMER -----------------------------
class Customer extends Vehicle {
    private String customerName;
    private String phone;

    public Customer(int id, String created, String updated,
                    String companyName, String location,
                    String branchName,
                    String vehicleType, String plateNumber,
                    String customerName, String phone)
            throws RentalDataException {

        super(id, created, updated, companyName, location, branchName,
                vehicleType, plateNumber);

        if (customerName == null || customerName.isEmpty())
            throw new RentalDataException("Customer name required");

        if (phone == null || !phone.matches("\\d{10}"))
            throw new RentalDataException("Phone must be 10 digits");

        this.customerName = customerName;
        this.phone = phone;
    }

    public String getCustomerName() { return customerName; }
    public String getPhone() { return phone; }
}

// ----------------------- 6) RENTAL -------------------------------
class Rental extends Customer {
    private int rentalDays;

    public Rental(int id, String created, String updated,
                  String companyName, String location,
                  String branchName,
                  String vehicleType, String plateNumber,
                  String customerName, String phone,
                  int rentalDays)
            throws RentalDataException {

        super(id, created, updated, companyName, location, branchName,
                vehicleType, plateNumber, customerName, phone);

        if (rentalDays <= 0)
            throw new RentalDataException("Rental days must be > 0");

        this.rentalDays = rentalDays;
    }

    public int getRentalDays() { return rentalDays; }
}

// ----------------------- 7) CHARGE -------------------------------
class Charge extends Rental {
    private double rentalRate; // per day

    public Charge(int id, String created, String updated,
                  String companyName, String location,
                  String branchName,
                  String vehicleType, String plateNumber,
                  String customerName, String phone,
                  int rentalDays,
                  double rentalRate)
            throws RentalDataException {

        super(id, created, updated, companyName, location, branchName,
                vehicleType, plateNumber, customerName, phone,
                rentalDays);

        if (rentalRate <= 0)
            throw new RentalDataException("Rental rate must be > 0");

        this.rentalRate = rentalRate;
    }

    public double getRentalRate() { return rentalRate; }
}

// ----------------------- 8) PAYMENT ------------------------------
class Payment extends Charge {
    private double penaltyCharge;

    public Payment(int id, String created, String updated,
                   String companyName, String location,
                   String branchName,
                   String vehicleType, String plateNumber,
                   String customerName, String phone,
                   int rentalDays,
                   double rentalRate,
                   double penaltyCharge)
            throws RentalDataException {

        super(id, created, updated, companyName, location, branchName,
                vehicleType, plateNumber, customerName, phone,
                rentalDays, rentalRate);

        if (penaltyCharge < 0)
            throw new RentalDataException("Penalty must be >= 0");

        this.penaltyCharge = penaltyCharge;
    }

    public double getPenaltyCharge() { return penaltyCharge; }
}

// ----------------------- 9) INVOICE -----------------------------
class Invoice extends Payment {
    private double totalCharge; // computed later

    public Invoice(int id, String created, String updated,
                   String companyName, String location,
                   String branchName,
                   String vehicleType, String plateNumber,
                   String customerName, String phone,
                   int rentalDays,
                   double rentalRate,
                   double penaltyCharge)
            throws RentalDataException {

        super(id, created, updated, companyName, location, branchName,
                vehicleType, plateNumber, customerName, phone,
                rentalDays, rentalRate, penaltyCharge);

        totalCharge = 0.0;
    }

    protected void setTotalCharge(double tc) throws RentalDataException {
        if (tc <= 0)
            throw new RentalDataException("Total charge must be > 0");

        this.totalCharge = tc;
    }

    public double getTotalCharge() { return totalCharge; }
}

// ----------------------- 10) FINAL CLASS — RentalRecord ---------
final class RentalRecord extends Invoice {

    public RentalRecord(int id, String created, String updated,
                        String companyName, String location,
                        String branchName,
                        String vehicleType, String plateNumber,
                        String customerName, String phone,
                        int rentalDays,
                        double rentalRate,
                        double penaltyCharge)
            throws RentalDataException {

        super(id, created, updated, companyName, location, branchName,
                vehicleType, plateNumber, customerName, phone,
                rentalDays, rentalRate, penaltyCharge);
    }

    public double calculateTotalCharge() throws RentalDataException {
        double baseCharge = getRentalDays() * getRentalRate();
        double total = baseCharge + getPenaltyCharge();

        setTotalCharge(total);
        return total;
    }

    public void printSummary(String sid) {
        System.out.println("\n------- VEHICLE RENTAL SUMMARY -------");
        System.out.println("Customer: " + getCustomerName());
        System.out.println("Vehicle: " + getVehicleType() + " | Plate: " + getPlateNumber());
        System.out.println("Rental Days: " + getRentalDays());
        System.out.printf("Rate/Day: %.2f\n", getRentalRate());
        System.out.printf("Penalty: %.2f\n", getPenaltyCharge());
        System.out.printf("Total Charge: %.2f | Student ID: %s\n", getTotalCharge(), sid);
        System.out.println("--------------------------------------");
    }
}

// ----------------------- MAIN PROGRAM ---------------------------
public class VehicleRentalMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final String SID = "27852";

        try {
            // Entity
            System.out.print("Entity ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Created Date: ");
            String created = sc.nextLine();

            System.out.print("Updated Date: ");
            String updated = sc.nextLine();

            // Company
            System.out.print("Company Name: ");
            String cname = sc.nextLine();

            System.out.print("Location: ");
            String loc = sc.nextLine();

            // Branch
            System.out.print("Branch Name: ");
            String bname = sc.nextLine();

            // Vehicle
            System.out.print("Vehicle Type: ");
            String vtype = sc.nextLine();

            System.out.print("Plate Number: ");
            String plate = sc.nextLine();

            // Customer
            System.out.print("Customer Name: ");
            String cust = sc.nextLine();

            System.out.print("Phone (10 digits): ");
            String phone = sc.nextLine();

            // Rental
            System.out.print("Rental Days: ");
            int days = Integer.parseInt(sc.nextLine());

            // Charge
            System.out.print("Rental Rate per Day: ");
            double rate = Double.parseDouble(sc.nextLine());

            // Payment
            System.out.print("Penalty Charge: ");
            double penalty = Double.parseDouble(sc.nextLine());

            // Create record
            RentalRecord record = new RentalRecord(
                    id, created, updated,
                    cname, loc,
                    bname,
                    vtype, plate,
                    cust, phone,
                    days,
                    rate,
                    penalty
            );

            double total = record.calculateTotalCharge();
            record.printSummary(SID);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + " | Student ID: 27852");
        }

        sc.close();
    }
}
