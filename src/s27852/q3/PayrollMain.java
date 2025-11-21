package s27852.q3;

import java.util.Scanner;

// --------------------- CUSTOM EXCEPTION ------------------------
class PayrollDataException extends Exception {
    public PayrollDataException(String msg) {
        super(msg);
    }
}

// --------------------- 1) ENTITY -------------------------------
class Entity {
    private int id;
    private String createdDate;
    private String updatedDate;

    public Entity(int id, String createdDate, String updatedDate) throws PayrollDataException {
        if (id <= 0) throw new PayrollDataException("id must be > 0");
        if (createdDate == null || createdDate.isEmpty()) throw new PayrollDataException("createdDate required");
        if (updatedDate == null || updatedDate.isEmpty()) throw new PayrollDataException("updatedDate required");

        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    public int getId() { return id; }
    public String getCreatedDate() { return createdDate; }
    public String getUpdatedDate() { return updatedDate; }
}

// --------------------- 2) COMPANY -------------------------------
class Company extends Entity {
    private String companyName;
    private String location;

    public Company(int id, String created, String updated,
                   String companyName, String location)
            throws PayrollDataException {
        super(id, created, updated);

        if (companyName == null || companyName.isEmpty())
            throw new PayrollDataException("Company name required");
        if (location == null || location.isEmpty())
            throw new PayrollDataException("Location required");

        this.companyName = companyName;
        this.location = location;
    }

    public String getCompanyName() { return companyName; }
    public String getLocation() { return location; }
}

// --------------------- 3) DEPARTMENT -------------------------------
class Department extends Company {
    private String departmentName;

    public Department(int id, String created, String updated,
                      String companyName, String location,
                      String departmentName)
            throws PayrollDataException {
        super(id, created, updated, companyName, location);

        if (departmentName == null || departmentName.isEmpty())
            throw new PayrollDataException("Department name required");

        this.departmentName = departmentName;
    }

    public String getDepartmentName() { return departmentName; }
}

// --------------------- 4) EMPLOYEE -------------------------------
class Employee extends Department {
    private String employeeName;
    private String position;

    public Employee(int id, String created, String updated,
                    String companyName, String location,
                    String departmentName,
                    String employeeName, String position)
            throws PayrollDataException {

        super(id, created, updated, companyName, location, departmentName);

        if (employeeName == null || employeeName.isEmpty())
            throw new PayrollDataException("Employee name required");
        if (position == null || position.isEmpty())
            throw new PayrollDataException("Position required");

        this.employeeName = employeeName;
        this.position = position;
    }

    public String getEmployeeName() { return employeeName; }
    public String getPosition() { return position; }
}

// --------------------- 5) ATTENDANCE -------------------------------
class Attendance extends Employee {
    private int workingDays; // > 0

    public Attendance(int id, String created, String updated,
                      String companyName, String location,
                      String departmentName,
                      String employeeName, String position,
                      int workingDays)
            throws PayrollDataException {
        super(id, created, updated, companyName, location, departmentName,
                employeeName, position);

        if (workingDays <= 0)
            throw new PayrollDataException("Working days must be > 0");

        this.workingDays = workingDays;
    }

    public int getWorkingDays() { return workingDays; }
}

// --------------------- 6) SALARY STRUCTURE -------------------------------
class SalaryStructure extends Attendance {
    private double basicSalary;

    public SalaryStructure(int id, String created, String updated,
                           String companyName, String location,
                           String departmentName,
                           String employeeName, String position,
                           int workingDays,
                           double basicSalary)
            throws PayrollDataException {

        super(id, created, updated, companyName, location, departmentName,
                employeeName, position, workingDays);

        if (basicSalary <= 0)
            throw new PayrollDataException("Basic salary must be > 0");

        this.basicSalary = basicSalary;
    }

    public double getBasicSalary() { return basicSalary; }
}

// --------------------- 7) ALLOWANCE -------------------------------
class Allowance extends SalaryStructure {
    private double transportAllowance;
    private double housingAllowance;

    public Allowance(int id, String created, String updated,
                     String companyName, String location,
                     String departmentName,
                     String employeeName, String position,
                     int workingDays,
                     double basicSalary,
                     double transportAllowance,
                     double housingAllowance)
            throws PayrollDataException {

        super(id, created, updated, companyName, location, departmentName,
                employeeName, position, workingDays, basicSalary);

        if (transportAllowance < 0)
            throw new PayrollDataException("Transport allowance must be >= 0");
        if (housingAllowance < 0)
            throw new PayrollDataException("Housing allowance must be >= 0");

        this.transportAllowance = transportAllowance;
        this.housingAllowance = housingAllowance;
    }

    public double getTransportAllowance() { return transportAllowance; }
    public double getHousingAllowance() { return housingAllowance; }
}

// --------------------- 8) DEDUCTION -------------------------------
class Deduction extends Allowance {
    private double taxDeduction;
    private double pensionDeduction;

    public Deduction(int id, String created, String updated,
                     String companyName, String location,
                     String departmentName,
                     String employeeName, String position,
                     int workingDays,
                     double basicSalary,
                     double transportAllowance,
                     double housingAllowance,
                     double taxDeduction,
                     double pensionDeduction)
            throws PayrollDataException {

        super(id, created, updated, companyName, location, departmentName,
                employeeName, position, workingDays,
                basicSalary, transportAllowance, housingAllowance);

        if (taxDeduction < 0)
            throw new PayrollDataException("Tax deduction must be >= 0");

        if (pensionDeduction < 0)
            throw new PayrollDataException("Pension deduction must be >= 0");

        this.taxDeduction = taxDeduction;
        this.pensionDeduction = pensionDeduction;
    }

    public double getTaxDeduction() { return taxDeduction; }
    public double getPensionDeduction() { return pensionDeduction; }
}

// --------------------- 9) PAYROLL -------------------------------
class Payroll extends Deduction {
    private double grossSalary; // computed

    public Payroll(int id, String created, String updated,
                   String companyName, String location,
                   String departmentName,
                   String employeeName, String position,
                   int workingDays,
                   double basicSalary,
                   double transportAllowance,
                   double housingAllowance,
                   double taxDeduction,
                   double pensionDeduction)
            throws PayrollDataException {

        super(id, created, updated, companyName, location, departmentName,
                employeeName, position, workingDays,
                basicSalary, transportAllowance, housingAllowance,
                taxDeduction, pensionDeduction);

        grossSalary = 0.0;
    }

    protected void setGrossSalary(double g) throws PayrollDataException {
        if (g <= 0) throw new PayrollDataException("Gross salary must be > 0");
        grossSalary = g;
    }

    public double getGrossSalary() { return grossSalary; }
}

// --------------------- 10) FINAL CLASS – PayrollRecord ---------------------
final class PayrollRecord extends Payroll {

    public PayrollRecord(int id, String created, String updated,
                         String companyName, String location,
                         String departmentName,
                         String employeeName, String position,
                         int workingDays,
                         double basicSalary,
                         double transportAllowance,
                         double housingAllowance,
                         double taxDeduction,
                         double pensionDeduction)
            throws PayrollDataException {

        super(id, created, updated, companyName, location, departmentName,
                employeeName, position, workingDays,
                basicSalary, transportAllowance, housingAllowance,
                taxDeduction, pensionDeduction);
    }

    public double computeNetSalary() throws PayrollDataException {
        double gross = getBasicSalary()
                + getTransportAllowance()
                + getHousingAllowance();

        setGrossSalary(gross);

        double net = gross - (getTaxDeduction() + getPensionDeduction());

        if (net <= 0)
            throw new PayrollDataException("Net salary must be > 0");

        return net;
    }

    public void printSummary(String sid, double net) {
        System.out.println("\n--------- PAYROLL SUMMARY ---------");
        System.out.println("Employee: " + getEmployeeName() + " | Position: " + getPosition());
        System.out.println("Department: " + getDepartmentName());
        System.out.printf("Basic Salary: %.2f\n", getBasicSalary());
        System.out.printf("Transport Allowance: %.2f\n", getTransportAllowance());
        System.out.printf("Housing Allowance: %.2f\n", getHousingAllowance());
        System.out.printf("Gross Salary: %.2f\n", getGrossSalary());
        System.out.printf("Tax Deduction: %.2f\n", getTaxDeduction());
        System.out.printf("Pension Deduction: %.2f\n", getPensionDeduction());
        System.out.printf("Net Salary: %.2f | Student ID: %s\n", net, sid);
        System.out.println("-----------------------------------");
    }
}

// --------------------- MAIN CLASS -------------------------------
public class PayrollMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final String SID = "27852";

        try {
            System.out.print("Enter Entity ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Created Date: ");
            String created = sc.nextLine();

            System.out.print("Updated Date: ");
            String updated = sc.nextLine();

            System.out.print("Company Name: ");
            String cname = sc.nextLine();

            System.out.print("Company Location: ");
            String loc = sc.nextLine();

            System.out.print("Department Name: ");
            String dept = sc.nextLine();

            System.out.print("Employee Name: ");
            String ename = sc.nextLine();

            System.out.print("Position: ");
            String pos = sc.nextLine();

            System.out.print("Working Days: ");
            int days = Integer.parseInt(sc.nextLine());

            System.out.print("Basic Salary: ");
            double basic = Double.parseDouble(sc.nextLine());

            System.out.print("Transport Allowance: ");
            double trans = Double.parseDouble(sc.nextLine());

            System.out.print("Housing Allowance: ");
            double house = Double.parseDouble(sc.nextLine());

            System.out.print("Tax Deduction: ");
            double tax = Double.parseDouble(sc.nextLine());

            System.out.print("Pension Deduction: ");
            double pens = Double.parseDouble(sc.nextLine());

            PayrollRecord rec = new PayrollRecord(
                    id, created, updated,
                    cname, loc,
                    dept, ename, pos,
                    days, basic, trans, house, tax, pens
            );

            double net = rec.computeNetSalary();
            rec.printSummary(SID, net);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + " | Student ID: 27852");
        }

        sc.close();
    }
}
