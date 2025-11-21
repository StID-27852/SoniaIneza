package s27852.q2;

import java.util.Scanner;

// --------------------- CUSTOM EXCEPTION ------------------------
class SchoolDataException extends Exception {
    public SchoolDataException(String msg) {
        super(msg);
    }
}

// --------------------- 1) ENTITY -------------------------------
class Entity {
    private int id;
    private String createdDate;
    private String updatedDate;

    public Entity(int id, String createdDate, String updatedDate) throws SchoolDataException {
        if (id <= 0) throw new SchoolDataException("id must be > 0");
        if (createdDate == null || createdDate.isEmpty()) throw new SchoolDataException("createdDate required");
        if (updatedDate == null || updatedDate.isEmpty()) throw new SchoolDataException("updatedDate required");
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    public int getId() { return id; }
    public String getCreatedDate() { return createdDate; }
    public String getUpdatedDate() { return updatedDate; }
}

// --------------------- 2) SCHOOL -------------------------------
class School extends Entity {
    private String schoolName;
    private String address;

    public School(int id, String created, String updated,
                  String schoolName, String address) throws SchoolDataException {
        super(id, created, updated);
        if (schoolName == null || schoolName.isEmpty()) throw new SchoolDataException("School name required");
        if (address == null || address.isEmpty()) throw new SchoolDataException("Address required");
        this.schoolName = schoolName;
        this.address = address;
    }

    public String getSchoolName() { return schoolName; }
    public String getAddress() { return address; }
}

// --------------------- 3) DEPARTMENT ---------------------------
class Department extends School {
    private String departmentName;

    public Department(int id, String created, String updated,
                      String schoolName, String address,
                      String departmentName) throws SchoolDataException {
        super(id, created, updated, schoolName, address);
        if (departmentName == null || departmentName.isEmpty())
            throw new SchoolDataException("Department name required");
        this.departmentName = departmentName;
    }

    public String getDepartmentName() { return departmentName; }
}

// --------------------- 4) TEACHER ------------------------------
class Teacher extends Department {
    private String teacherName;
    private String qualification;

    public Teacher(int id, String created, String updated,
                   String schoolName, String address,
                   String departmentName,
                   String teacherName, String qualification)
            throws SchoolDataException {
        super(id, created, updated, schoolName, address, departmentName);
        if (teacherName == null || teacherName.isEmpty()) throw new SchoolDataException("Teacher name required");
        if (qualification == null || qualification.isEmpty()) throw new SchoolDataException("Qualification required");
        this.teacherName = teacherName;
        this.qualification = qualification;
    }

    public String getTeacherName() { return teacherName; }
    public String getQualification() { return qualification; }
}

// --------------------- 5) STUDENT ------------------------------
class Student extends Teacher {
    private String studentName;
    private int age;

    public Student(int id, String created, String updated,
                   String schoolName, String address,
                   String deptName,
                   String tName, String qual,
                   String studentName, int age) throws SchoolDataException {
        super(id, created, updated, schoolName, address, deptName, tName, qual);
        if (studentName == null || studentName.isEmpty()) throw new SchoolDataException("Student name required");
        if (age <= 0) throw new SchoolDataException("Age must be > 0");
        this.studentName = studentName;
        this.age = age;
    }

    public String getStudentName() { return studentName; }
    public int getAge() { return age; }
}

// --------------------- 6) COURSE -------------------------------
class Course extends Student {
    private String courseName;
    private double courseFee;

    public Course(int id, String created, String updated,
                  String schoolName, String address,
                  String deptName, String tName, String qual,
                  String studentName, int age,
                  String courseName, double courseFee) throws SchoolDataException {
        super(id, created, updated, schoolName, address, deptName, tName, qual, studentName, age);
        if (courseName == null || courseName.isEmpty()) throw new SchoolDataException("Course name required");
        if (courseFee <= 0) throw new SchoolDataException("Course fee must be > 0");
        this.courseName = courseName;
        this.courseFee = courseFee;
    }

    public String getCourseName() { return courseName; }
    public double getCourseFee() { return courseFee; }
}

// --------------------- 7) ENROLLMENT ---------------------------
class Enrollment extends Course {
    private String enrollmentDate;

    public Enrollment(int id, String created, String updated,
                      String schoolName, String address,
                      String deptName, String tName, String qual,
                      String studentName, int age,
                      String courseName, double courseFee,
                      String enrollmentDate) throws SchoolDataException {
        super(id, created, updated, schoolName, address, deptName, tName, qual, studentName, age, courseName, courseFee);
        if (enrollmentDate == null || enrollmentDate.isEmpty())
            throw new SchoolDataException("Enrollment date required");
        this.enrollmentDate = enrollmentDate;
    }

    public String getEnrollmentDate() { return enrollmentDate; }
}

// --------------------- 8) ASSESSMENT ---------------------------
class Assessment extends Enrollment {
    private double examScore;

    public Assessment(int id, String created, String updated,
                      String schoolName, String address,
                      String deptName, String tName, String qual,
                      String studentName, int age,
                      String courseName, double courseFee,
                      String enrollmentDate, double examScore)
            throws SchoolDataException {
        super(id, created, updated, schoolName, address, deptName, tName, qual,
                studentName, age, courseName, courseFee, enrollmentDate);

        if (examScore < 0 || examScore > 100)
            throw new SchoolDataException("Score must be between 0 and 100");

        this.examScore = examScore;
    }

    public double getExamScore() { return examScore; }
}

// --------------------- 9) FEE ---------------------------------
class Fee extends Assessment {
    private double libraryFee;
    private double activityFee;
    private double totalFee;

    public Fee(int id, String created, String updated,
               String schoolName, String address,
               String deptName, String tName, String qual,
               String studentName, int age,
               String courseName, double courseFee,
               String enrollmentDate, double examScore,
               double libraryFee, double activityFee)
            throws SchoolDataException {
        super(id, created, updated, schoolName, address, deptName, tName, qual,
                studentName, age, courseName, courseFee, enrollmentDate, examScore);

        if (libraryFee < 0) throw new SchoolDataException("Library fee must be >= 0");
        if (activityFee < 0) throw new SchoolDataException("Activity fee must be >= 0");

        this.libraryFee = libraryFee;
        this.activityFee = activityFee;
    }

    public double getLibraryFee() { return libraryFee; }
    public double getActivityFee() { return activityFee; }

    protected void setTotalFee(double total) throws SchoolDataException {
        if (total <= 0) throw new SchoolDataException("Total fee must be > 0");
        this.totalFee = total;
    }

    public double getTotalFee() { return totalFee; }
}

// --------------------- 10) FINAL CLASS -------------------------
final class SchoolRecord extends Fee {

    public SchoolRecord(int id, String created, String updated,
                        String schoolName, String address,
                        String deptName, String tName, String qual,
                        String studentName, int age,
                        String courseName, double courseFee,
                        String enrollmentDate, double examScore,
                        double libraryFee, double activityFee)
            throws SchoolDataException {
        super(id, created, updated, schoolName, address, deptName, tName, qual,
                studentName, age, courseName, courseFee, enrollmentDate, examScore,
                libraryFee, activityFee);
    }

    public double computeTotalFee() throws SchoolDataException {
        double total = getCourseFee() + getLibraryFee() + getActivityFee();
        setTotalFee(total);
        return total;
    }

    public void printSummary(String sid) {
        System.out.println("\n-------- SCHOOL RECORD --------");
        System.out.println("Student: " + getStudentName() + " (Age: " + getAge() + ")");
        System.out.println("Course: " + getCourseName());
        System.out.println("Teacher: " + getTeacherName() + " | " + getQualification());
        System.out.println("Department: " + getDepartmentName());
        System.out.println("Exam Score: " + getExamScore());
        System.out.printf("Total Fee: %.2f", getTotalFee());
        System.out.println(" | Student ID: " + sid);
        System.out.println("--------------------------------");
    }
}

// --------------------- MAIN CLASS ------------------------------
public class SchoolMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final String SID = "27852";

        try {
            System.out.print("Enter Entity ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Created Date: ");
            String created = sc.nextLine();

            System.out.print("Enter Updated Date: ");
            String updated = sc.nextLine();

            System.out.print("Enter School Name: ");
            String sname = sc.nextLine();

            System.out.print("Enter School Address: ");
            String addr = sc.nextLine();

            System.out.print("Enter Department Name: ");
            String dept = sc.nextLine();

            System.out.print("Enter Teacher Name: ");
            String tname = sc.nextLine();

            System.out.print("Enter Qualification: ");
            String qual = sc.nextLine();

            System.out.print("Enter Student Name: ");
            String stname = sc.nextLine();

            System.out.print("Enter Student Age: ");
            int age = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Course Name: ");
            String cname = sc.nextLine();

            System.out.print("Enter Course Fee: ");
            double cfee = Double.parseDouble(sc.nextLine());

            System.out.print("Enter Enrollment Date: ");
            String edate = sc.nextLine();

            System.out.print("Enter Exam Score: ");
            double score = Double.parseDouble(sc.nextLine());

            System.out.print("Enter Library Fee: ");
            double lfee = Double.parseDouble(sc.nextLine());

            System.out.print("Enter Activity Fee: ");
            double afee = Double.parseDouble(sc.nextLine());

            // Create object
            SchoolRecord record = new SchoolRecord(
                    id, created, updated,
                    sname, addr,
                    dept, tname, qual,
                    stname, age,
                    cname, cfee,
                    edate, score,
                    lfee, afee
            );

            record.computeTotalFee();
            record.printSummary(SID);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + " | Student ID: " + SID);
        }

        sc.close();
    }
}
