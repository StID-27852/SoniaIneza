package s27852.q1;

import java.util.Scanner;
import java.util.regex.Pattern;

/* =======================================================
   QUESTION 1 – HOSPITAL MANAGEMENT SYSTEM (10 CLASSES)
   CLEAN, FIXED, FULLY WORKING VERSION
   All output concatenated with Student ID: 27852
   ======================================================= */

// ---------------------- Custom Exception ----------------------
class HospitalDataException extends Exception {
    public HospitalDataException(String message) { super(message); }
}

// ---------------------- 1) Entity ----------------------
class Entity {
    private int id;
    private String createdDate;
    private String updatedDate;

    public Entity(int id, String createdDate, String updatedDate) throws HospitalDataException {
        if (id <= 0) throw new HospitalDataException("id must be > 0");
        if (createdDate == null || createdDate.trim().isEmpty())
            throw new HospitalDataException("createdDate cannot be empty");
        if (updatedDate == null || updatedDate.trim().isEmpty())
            throw new HospitalDataException("updatedDate cannot be empty");

        this.id = id;
        this.createdDate = createdDate.trim();
        this.updatedDate = updatedDate.trim();
    }

    public int getId() { return id; }
    public String getCreatedDate() { return createdDate; }
    public String getUpdatedDate() { return updatedDate; }
}

// ---------------------- 2) Hospital ----------------------
class Hospital extends Entity {
    private String hospitalName;
    private String address;
    private String phoneNumber;
    private String email;

    private static final Pattern PHONE = Pattern.compile("\\d{10}");
    private static final Pattern EMAIL = Pattern.compile("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$");

    public Hospital(int id, String createdDate, String updatedDate,
                    String hospitalName, String address, String phoneNumber, String email)
            throws HospitalDataException {

        super(id, createdDate, updatedDate);

        if (hospitalName == null || hospitalName.trim().isEmpty())
            throw new HospitalDataException("hospitalName cannot be empty");
        if (address == null || address.trim().isEmpty())
            throw new HospitalDataException("address cannot be empty");
        if (phoneNumber == null || !PHONE.matcher(phoneNumber.trim()).matches())
            throw new HospitalDataException("phoneNumber must be 10 digits");
        if (email == null || !EMAIL.matcher(email.trim()).matches())
            throw new HospitalDataException("invalid email");

        this.hospitalName = hospitalName.trim();
        this.address = address.trim();
        this.phoneNumber = phoneNumber.trim();
        this.email = email.trim();
    }

    public String getHospitalName() { return hospitalName; }
    public String getAddress() { return address; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getEmail() { return email; }
}

// ---------------------- 3) Department ----------------------
class Department extends Hospital {
    private String departmentName;
    private String departmentCode;

    public Department(int id, String createdDate, String updatedDate,
                      String hospitalName, String address, String phoneNumber, String email,
                      String departmentName, String departmentCode)
            throws HospitalDataException {

        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email);

        if (departmentName == null || departmentName.trim().isEmpty())
            throw new HospitalDataException("departmentName cannot be empty");

        if (departmentCode == null || departmentCode.trim().length() < 3
                || !departmentCode.matches("^[A-Za-z0-9]+$"))
            throw new HospitalDataException("departmentCode must be alphanumeric >= 3 chars");

        this.departmentName = departmentName.trim();
        this.departmentCode = departmentCode.trim();
    }

    public String getDepartmentName() { return departmentName; }
    public String getDepartmentCode() { return departmentCode; }
}

// ---------------------- 4) Doctor ----------------------
class Doctor extends Department {
    private String doctorName;
    private String specialization;
    private String doctorEmail;
    private String doctorPhone;

    private static final Pattern PHONE = Pattern.compile("\\d{10}");
    private static final Pattern EMAIL = Pattern.compile("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$");

    public Doctor(int id, String createdDate, String updatedDate,
                  String hospitalName, String address, String phoneNumber, String email,
                  String departmentName, String departmentCode,
                  String doctorName, String specialization, String doctorEmail, String doctorPhone)
            throws HospitalDataException {

        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email,
                departmentName, departmentCode);

        if (doctorName == null || doctorName.trim().isEmpty())
            throw new HospitalDataException("doctorName cannot be empty");

        if (specialization == null || specialization.trim().isEmpty())
            throw new HospitalDataException("specialization cannot be empty");

        if (doctorEmail == null || !EMAIL.matcher(doctorEmail.trim()).matches())
            throw new HospitalDataException("invalid doctorEmail");

        if (doctorPhone == null || !PHONE.matcher(doctorPhone.trim()).matches())
            throw new HospitalDataException("doctorPhone must be 10 digits");

        this.doctorName = doctorName.trim();
        this.specialization = specialization.trim();
        this.doctorEmail = doctorEmail.trim();
        this.doctorPhone = doctorPhone.trim();
    }

    public String getDoctorName() { return doctorName; }
    public String getSpecialization() { return specialization; }
    public String getDoctorEmail() { return doctorEmail; }
    public String getDoctorPhone() { return doctorPhone; }
}

// ---------------------- 5) Nurse ----------------------
class Nurse extends Doctor {
    private String nurseName;
    private String shift;
    private int yearsOfExperience;

    public Nurse(int id, String createdDate, String updatedDate,
                 String hospitalName, String address, String phoneNumber, String email,
                 String departmentName, String departmentCode,
                 String doctorName, String specialization, String doctorEmail, String doctorPhone,
                 String nurseName, String shift, int yearsOfExperience)
            throws HospitalDataException {

        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email,
                departmentName, departmentCode, doctorName, specialization, doctorEmail, doctorPhone);

        if (nurseName == null || nurseName.trim().isEmpty())
            throw new HospitalDataException("nurseName cannot be empty");

        if (shift == null || !(shift.equalsIgnoreCase("Day") || shift.equalsIgnoreCase("Night")))
            throw new HospitalDataException("shift must be Day or Night");

        if (yearsOfExperience < 0)
            throw new HospitalDataException("yearsOfExperience must be >= 0");

        this.nurseName = nurseName.trim();
        this.shift = shift.equalsIgnoreCase("Day") ? "Day" : "Night";
        this.yearsOfExperience = yearsOfExperience;
    }

    public String getNurseName() { return nurseName; }
    public String getShift() { return shift; }
    public int getYearsOfExperience() { return yearsOfExperience; }
}

// ---------------------- 6) Patient ----------------------
class Patient extends Nurse {
    private String patientName;
    private int age;
    private String gender;
    private String contactNumber;

    private static final Pattern PHONE = Pattern.compile("\\d{10}");

    public Patient(int id, String createdDate, String updatedDate,
                   String hospitalName, String address, String phoneNumber, String email,
                   String departmentName, String departmentCode,
                   String doctorName, String specialization, String doctorEmail, String doctorPhone,
                   String nurseName, String shift, int yearsOfExperience,
                   String patientName, int age, String gender, String contactNumber)
            throws HospitalDataException {

        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email,
                departmentName, departmentCode, doctorName, specialization, doctorEmail, doctorPhone,
                nurseName, shift, yearsOfExperience);

        if (patientName == null || patientName.trim().isEmpty())
            throw new HospitalDataException("patientName cannot be empty");

        if (age <= 0)
            throw new HospitalDataException("age must be > 0");

        if (gender == null || !(gender.equalsIgnoreCase("Male") ||
                gender.equalsIgnoreCase("Female") || gender.equalsIgnoreCase("Other")))
            throw new HospitalDataException("gender must be Male/Female/Other");

        if (contactNumber == null || !PHONE.matcher(contactNumber.trim()).matches())
            throw new HospitalDataException("contactNumber must be 10 digits");

        this.patientName = patientName.trim();
        this.age = age;
        this.gender = gender.substring(0,1).toUpperCase() + gender.substring(1).toLowerCase();
        this.contactNumber = contactNumber.trim();
    }

    public String getPatientName() { return patientName; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getContactNumber() { return contactNumber; }
}

// ---------------------- 7) Admission ----------------------
class Admission extends Patient {
    private String admissionDate;
    private String roomNumber;
    private double roomCharges;

    public Admission(int id, String createdDate, String updatedDate,
                     String hospitalName, String address, String phoneNumber, String email,
                     String departmentName, String departmentCode,
                     String doctorName, String specialization, String doctorEmail, String doctorPhone,
                     String nurseName, String shift, int yearsOfExperience,
                     String patientName, int age, String gender, String contactNumber,
                     String admissionDate, String roomNumber, double roomCharges)
            throws HospitalDataException {

        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email,
                departmentName, departmentCode, doctorName, specialization, doctorEmail, doctorPhone,
                nurseName, shift, yearsOfExperience,
                patientName, age, gender, contactNumber);

        if (admissionDate == null || admissionDate.trim().isEmpty())
            throw new HospitalDataException("admissionDate cannot be empty");

        if (roomNumber == null || roomNumber.trim().isEmpty())
            throw new HospitalDataException("roomNumber cannot be empty");

        if (roomCharges <= 0)
            throw new HospitalDataException("roomCharges must be > 0");

        this.admissionDate = admissionDate.trim();
        this.roomNumber = roomNumber.trim();
        this.roomCharges = roomCharges;
    }

    public String getAdmissionDate() { return admissionDate; }
    public String getRoomNumber() { return roomNumber; }
    public double getRoomCharges() { return roomCharges; }
}

// ---------------------- 8) Treatment ----------------------
class Treatment extends Admission {
    private String diagnosis;
    private String treatmentGiven;
    private double treatmentCost;

    public Treatment(int id, String createdDate, String updatedDate,
                     String hospitalName, String address, String phoneNumber, String email,
                     String departmentName, String departmentCode,
                     String doctorName, String specialization, String doctorEmail, String doctorPhone,
                     String nurseName, String shift, int yearsOfExperience,
                     String patientName, int age, String gender, String contactNumber,
                     String admissionDate, String roomNumber, double roomCharges,
                     String diagnosis, String treatmentGiven, double treatmentCost)
            throws HospitalDataException {

        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email,
                departmentName, departmentCode, doctorName, specialization, doctorEmail, doctorPhone,
                nurseName, shift, yearsOfExperience,
                patientName, age, gender, contactNumber,
                admissionDate, roomNumber, roomCharges);

        if (diagnosis == null || diagnosis.trim().isEmpty())
            throw new HospitalDataException("diagnosis cannot be empty");

        if (treatmentGiven == null || treatmentGiven.trim().isEmpty())
            throw new HospitalDataException("treatmentGiven cannot be empty");

        if (treatmentCost <= 0)
            throw new HospitalDataException("treatmentCost must be > 0");

        this.diagnosis = diagnosis.trim();
        this.treatmentGiven = treatmentGiven.trim();
        this.treatmentCost = treatmentCost;
    }

    public String getDiagnosis() { return diagnosis; }
    public String getTreatmentGiven() { return treatmentGiven; }
    public double getTreatmentCost() { return treatmentCost; }
}

// ---------------------- 9) Bill ----------------------
class Bill extends Treatment {
    private double doctorFee;
    private double medicineCost;
    private double totalBill;

    public Bill(int id, String createdDate, String updatedDate,
                String hospitalName, String address, String phoneNumber, String email,
                String departmentName, String departmentCode,
                String doctorName, String specialization, String doctorEmail, String doctorPhone,
                String nurseName, String shift, int yearsOfExperience,
                String patientName, int age, String gender, String contactNumber,
                String admissionDate, String roomNumber, double roomCharges,
                String diagnosis, String treatmentGiven, double treatmentCost,
                double doctorFee, double medicineCost)
            throws HospitalDataException {

        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email,
                departmentName, departmentCode, doctorName, specialization, doctorEmail, doctorPhone,
                nurseName, shift, yearsOfExperience,
                patientName, age, gender, contactNumber,
                admissionDate, roomNumber, roomCharges,
                diagnosis, treatmentGiven, treatmentCost);

        if (doctorFee < 0) throw new HospitalDataException("doctorFee must be >= 0");
        if (medicineCost < 0) throw new HospitalDataException("medicineCost must be >= 0");

        this.doctorFee = doctorFee;
        this.medicineCost = medicineCost;
    }

    public double getDoctorFee() { return doctorFee; }
    public double getMedicineCost() { return medicineCost; }
    public double getTotalBill() { return totalBill; }

    protected void setTotalBill(double total) throws HospitalDataException {
        if (total <= 0)
            throw new HospitalDataException("totalBill must be > 0");

        this.totalBill = total;
    }
}

// ---------------------- 10) HospitalRecord (Final Class) ----------------------
final class HospitalRecord extends Bill {

    public HospitalRecord(int id, String createdDate, String updatedDate,
                          String hospitalName, String address, String phoneNumber, String email,
                          String departmentName, String departmentCode,
                          String doctorName, String specialization, String doctorEmail, String doctorPhone,
                          String nurseName, String shift, int yearsOfExperience,
                          String patientName, int age, String gender, String contactNumber,
                          String admissionDate, String roomNumber, double roomCharges,
                          String diagnosis, String treatmentGiven, double treatmentCost,
                          double doctorFee, double medicineCost)
            throws HospitalDataException {

        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email,
                departmentName, departmentCode, doctorName, specialization, doctorEmail, doctorPhone,
                nurseName, shift, yearsOfExperience,
                patientName, age, gender, contactNumber,
                admissionDate, roomNumber, roomCharges,
                diagnosis, treatmentGiven, treatmentCost,
                doctorFee, medicineCost);
    }

    public double generateBill() throws HospitalDataException {
        double total = getRoomCharges()
                + getTreatmentCost()
                + getDoctorFee()
                + getMedicineCost();

        setTotalBill(total);
        return total;
    }

    public void printSummary(String studentId) {
        System.out.println("----- HOSPITAL RECORD -----");
        System.out.println("Hospital: " + getHospitalName());
        System.out.println("Department: " + getDepartmentName());
        System.out.println("Doctor: " + getDoctorName());
        System.out.println("Nurse: " + getNurseName());
        System.out.println("Patient: " + getPatientName());
        System.out.printf("Total Bill: %.2f | Student ID: %s\n", getTotalBill(), studentId);
        System.out.println("---------------------------");
    }
}

// ---------------------- MAIN CLASS ----------------------
public class HospitalSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final String STUDENT_ID = "27852";

        try {
            System.out.print("Enter Entity ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Created Date: ");
            String createdDate = sc.nextLine();

            System.out.print("Enter Updated Date: ");
            String updatedDate = sc.nextLine();

            System.out.print("Enter Hospital Name: ");
            String hospitalName = sc.nextLine();

            System.out.print("Enter Hospital Address: ");
            String address = sc.nextLine();

            System.out.print("Enter Hospital Phone (10 digits): ");
            String hospitalPhone = sc.nextLine();

            System.out.print("Enter Hospital Email: ");
            String hospitalEmail = sc.nextLine();

            System.out.print("Enter Department Name: ");
            String deptName = sc.nextLine();

            System.out.print("Enter Department Code: ");
            String deptCode = sc.nextLine();

            System.out.print("Enter Doctor Name: ");
            String doctorName = sc.nextLine();

            System.out.print("Enter Specialization: ");
            String specialization = sc.nextLine();

            System.out.print("Enter Doctor Email: ");
            String doctorEmail = sc.nextLine();

            System.out.print("Enter Doctor Phone (10 digits): ");
            String doctorPhone = sc.nextLine();

            System.out.print("Enter Nurse Name: ");
            String nurseName = sc.nextLine();

            System.out.print("Enter Nurse Shift (Day/Night): ");
            String shift = sc.nextLine();

            System.out.print("Enter Years of Experience: ");
            int yearsExp = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Patient Name: ");
            String patientName = sc.nextLine();

            System.out.print("Enter Patient Age: ");
            int age = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Patient Gender: ");
            String gender = sc.nextLine();

            System.out.print("Enter Patient Contact Number (10 digits): ");
            String contactNumber = sc.nextLine();

            System.out.print("Enter Admission Date: ");
            String admissionDate = sc.nextLine();

            System.out.print("Enter Room Number: ");
            String roomNumber = sc.nextLine();

            System.out.print("Enter Room Charges: ");
            double roomCharges = Double.parseDouble(sc.nextLine());

            System.out.print("Enter Diagnosis: ");
            String diagnosis = sc.nextLine();

            System.out.print("Enter Treatment Given: ");
            String treatmentGiven = sc.nextLine();

            System.out.print("Enter Treatment Cost: ");
            double treatmentCost = Double.parseDouble(sc.nextLine());

            System.out.print("Enter Doctor Fee: ");
            double doctorFee = Double.parseDouble(sc.nextLine());

            System.out.print("Enter Medicine Cost: ");
            double medicineCost = Double.parseDouble(sc.nextLine());

            HospitalRecord record = new HospitalRecord(
                    id, createdDate, updatedDate,
                    hospitalName, address, hospitalPhone, hospitalEmail,
                    deptName, deptCode,
                    doctorName, specialization, doctorEmail, doctorPhone,
                    nurseName, shift, yearsExp,
                    patientName, age, gender, contactNumber,
                    admissionDate, roomNumber, roomCharges,
                    diagnosis, treatmentGiven, treatmentCost,
                    doctorFee, medicineCost
            );

            record.generateBill();
            System.out.println();
            record.printSummary(STUDENT_ID);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + " | Student ID: 27852");
        }
    }
}
