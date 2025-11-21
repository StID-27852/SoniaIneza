package s27852.q7;

import java.util.Scanner;
import java.util.regex.Pattern;

/*
 QUESTION 7 — REAL ESTATE MANAGEMENT SYSTEM
 Entity → Property → Location → Owner → Tenant → LeaseAgreement → Payment → Maintenance → Report → RealEstateRecord (final)

 Final computation:
     totalCost = rentAmount + maintenanceCost

 Output rule:
     All output MUST end with Student ID: 27852
*/

// ----------------  CUSTOM EXCEPTION ----------------
class RealEstateException extends Exception {
    public RealEstateException(String msg) { super(msg); }
}

// ---------------- 1) ENTITY ------------------------
class Entity {
    private int id;
    private String createdDate;
    private String updatedDate;

    public Entity(int id, String createdDate, String updatedDate) throws RealEstateException {
        if (id <= 0) throw new RealEstateException("ID must be > 0");
        if (createdDate == null || createdDate.isEmpty()) throw new RealEstateException("createdDate required");
        if (updatedDate == null || updatedDate.isEmpty()) throw new RealEstateException("updatedDate required");
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    public int getId() { return id; }
}

// ---------------- 2) PROPERTY ----------------------
class Property extends Entity {
    private String propertyName;
    private String propertyType; // e.g. House, Apartment

    public Property(int id, String createdDate, String updatedDate,
                    String propertyName, String propertyType)
            throws RealEstateException {
        super(id, createdDate, updatedDate);
        if (propertyName == null || propertyName.isEmpty()) throw new RealEstateException("propertyName required");
        if (propertyType == null || propertyType.isEmpty()) throw new RealEstateException("propertyType required");
        this.propertyName = propertyName;
        this.propertyType = propertyType;
    }

    public String getPropertyName() { return propertyName; }
    public String getPropertyType() { return propertyType; }
}

// ---------------- 3) LOCATION -----------------------
class Location extends Property {
    private String address;
    private String city;

    public Location(int id, String createdDate, String updatedDate,
                    String propertyName, String propertyType,
                    String address, String city)
            throws RealEstateException {
        super(id, createdDate, updatedDate, propertyName, propertyType);
        if (address == null || address.isEmpty()) throw new RealEstateException("address required");
        if (city == null || city.isEmpty()) throw new RealEstateException("city required");
        this.address = address;
        this.city = city;
    }

    public String getAddress() { return address; }
    public String getCity() { return city; }
}

// ---------------- 4) OWNER --------------------------
class Owner extends Location {
    private String ownerName;
    private String ownerPhone;

    private static final Pattern PHONE = Pattern.compile("\\d{10}");

    public Owner(int id, String createdDate, String updatedDate,
                 String propertyName, String propertyType,
                 String address, String city,
                 String ownerName, String ownerPhone)
            throws RealEstateException {
        super(id, createdDate, updatedDate, propertyName, propertyType, address, city);
        if (ownerName == null || ownerName.isEmpty()) throw new RealEstateException("ownerName required");
        if (ownerPhone == null || !PHONE.matcher(ownerPhone).matches())
            throw new RealEstateException("ownerPhone must be 10 digits");
        this.ownerName = ownerName;
        this.ownerPhone = ownerPhone;
    }

    public String getOwnerName() { return ownerName; }
    public String getOwnerPhone() { return ownerPhone; }
}

// ---------------- 5) TENANT -------------------------
class Tenant extends Owner {
    private String tenantName;
    private String tenantEmail;

    private static final Pattern EMAIL = Pattern.compile("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$");

    public Tenant(int id, String createdDate, String updatedDate,
                  String propertyName, String propertyType,
                  String address, String city,
                  String ownerName, String ownerPhone,
                  String tenantName, String tenantEmail)
            throws RealEstateException {
        super(id, createdDate, updatedDate, propertyName, propertyType, address, city,
                ownerName, ownerPhone);
        if (tenantName == null || tenantName.isEmpty()) throw new RealEstateException("tenantName required");
        if (tenantEmail == null || !EMAIL.matcher(tenantEmail).matches())
            throw new RealEstateException("invalid tenantEmail");
        this.tenantName = tenantName;
        this.tenantEmail = tenantEmail;
    }

    public String getTenantName() { return tenantName; }
    public String getTenantEmail() { return tenantEmail; }
}

// ---------------- 6) LEASE AGREEMENT ----------------
class LeaseAgreement extends Tenant {
    private String startDate;
    private String endDate;

    public LeaseAgreement(int id, String createdDate, String updatedDate,
                          String propertyName, String propertyType,
                          String address, String city,
                          String ownerName, String ownerPhone,
                          String tenantName, String tenantEmail,
                          String startDate, String endDate)
            throws RealEstateException {
        super(id, createdDate, updatedDate, propertyName, propertyType, address, city,
                ownerName, ownerPhone, tenantName, tenantEmail);
        if (startDate == null || startDate.isEmpty()) throw new RealEstateException("startDate required");
        if (endDate == null || endDate.isEmpty()) throw new RealEstateException("endDate required");
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getStartDate() { return startDate; }
    public String getEndDate() { return endDate; }
}

// ---------------- 7) PAYMENT -------------------------
class Payment extends LeaseAgreement {
    private double rentAmount; // > 0

    public Payment(int id, String createdDate, String updatedDate,
                   String propertyName, String propertyType,
                   String address, String city,
                   String ownerName, String ownerPhone,
                   String tenantName, String tenantEmail,
                   String startDate, String endDate,
                   double rentAmount)
            throws RealEstateException {
        super(id, createdDate, updatedDate, propertyName, propertyType, address, city,
                ownerName, ownerPhone, tenantName, tenantEmail, startDate, endDate);
        if (rentAmount <= 0) throw new RealEstateException("rentAmount must be > 0");
        this.rentAmount = rentAmount;
    }

    public double getRentAmount() { return rentAmount; }
}

// ---------------- 8) MAINTENANCE ---------------------
class Maintenance extends Payment {
    private double maintenanceCost; // >= 0

    public Maintenance(int id, String createdDate, String updatedDate,
                       String propertyName, String propertyType,
                       String address, String city,
                       String ownerName, String ownerPhone,
                       String tenantName, String tenantEmail,
                       String startDate, String endDate,
                       double rentAmount,
                       double maintenanceCost)
            throws RealEstateException {
        super(id, createdDate, updatedDate, propertyName, propertyType, address, city,
                ownerName, ownerPhone, tenantName, tenantEmail,
                startDate, endDate, rentAmount);
        if (maintenanceCost < 0) throw new RealEstateException("maintenanceCost must be >= 0");
        this.maintenanceCost = maintenanceCost;
    }

    public double getMaintenanceCost() { return maintenanceCost; }
}

// ---------------- 9) REPORT ---------------------------
class Report extends Maintenance {
    private double totalCost;

    public Report(int id, String createdDate, String updatedDate,
                  String propertyName, String propertyType,
                  String address, String city,
                  String ownerName, String ownerPhone,
                  String tenantName, String tenantEmail,
                  String startDate, String endDate,
                  double rentAmount, double maintenanceCost)
            throws RealEstateException {
        super(id, createdDate, updatedDate, propertyName, propertyType, address, city,
                ownerName, ownerPhone, tenantName, tenantEmail,
                startDate, endDate, rentAmount, maintenanceCost);
        this.totalCost = 0.0;
    }

    protected void setTotalCost(double tc) throws RealEstateException {
        if (tc <= 0) throw new RealEstateException("totalCost must be > 0");
        this.totalCost = tc;
    }

    public double getTotalCost() { return totalCost; }
}

// ---------------- 10) FINAL CLASS ---------------------
final class RealEstateRecord extends Report {

    public RealEstateRecord(int id, String createdDate, String updatedDate,
                            String propertyName, String propertyType,
                            String address, String city,
                            String ownerName, String ownerPhone,
                            String tenantName, String tenantEmail,
                            String startDate, String endDate,
                            double rentAmount, double maintenanceCost)
            throws RealEstateException {
        super(id, createdDate, updatedDate, propertyName, propertyType, address, city,
                ownerName, ownerPhone, tenantName, tenantEmail,
                startDate, endDate, rentAmount, maintenanceCost);
    }

    public double generateTotalCost() throws RealEstateException {
        double total = getRentAmount() + getMaintenanceCost();
        setTotalCost(total);
        return total;
    }

    public void printSummary(String sid) {
        System.out.println("\n======== REAL ESTATE SUMMARY ========");
        System.out.println("Property: " + getPropertyName() + " (" + getPropertyType() + ")");
        System.out.println("Address: " + getAddress() + ", " + getCity());
        System.out.println("Owner: " + getOwnerName());
        System.out.println("Tenant: " + getTenantName());
        System.out.printf("Rent Amount: %.2f\n", getRentAmount());
        System.out.printf("Maintenance Cost: %.2f\n", getMaintenanceCost());
        System.out.printf("Total Monthly Cost: %.2f | Student ID: %s\n", getTotalCost(), sid);
        System.out.println("======================================");
    }
}

// ---------------------- MAIN -------------------------
public class RealEstateMain {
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

            // Property
            System.out.print("Property Name: ");
            String pname = sc.nextLine();

            System.out.print("Property Type: ");
            String ptype = sc.nextLine();

            // Location
            System.out.print("Address: ");
            String address = sc.nextLine();

            System.out.print("City: ");
            String city = sc.nextLine();

            // Owner
            System.out.print("Owner Name: ");
            String ownerName = sc.nextLine();

            System.out.print("Owner Phone (10 digits): ");
            String ownerPhone = sc.nextLine();

            // Tenant
            System.out.print("Tenant Name: ");
            String tenantName = sc.nextLine();

            System.out.print("Tenant Email: ");
            String tenantEmail = sc.nextLine();

            // Lease
            System.out.print("Start Date: ");
            String start = sc.nextLine();

            System.out.print("End Date: ");
            String end = sc.nextLine();

            // Payment
            System.out.print("Rent Amount: ");
            double rent = Double.parseDouble(sc.nextLine());

            // Maintenance
            System.out.print("Maintenance Cost: ");
            double mCost = Double.parseDouble(sc.nextLine());

            // Final object
            RealEstateRecord rec = new RealEstateRecord(
                    id, created, updated,
                    pname, ptype,
                    address, city,
                    ownerName, ownerPhone,
                    tenantName, tenantEmail,
                    start, end,
                    rent, mCost
            );

            rec.generateTotalCost();
            rec.printSummary(SID);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + " | Student ID: 27852");
        }

        sc.close();
    }
}
