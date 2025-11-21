package s27852.q8;

import java.util.Scanner;
import java.util.regex.Pattern;

/*
 Question 8 — Library Management System
 Single-file implementation with 10 classes:
 Entity -> Library -> Section -> Book -> Author -> Member -> Borrow -> Return -> Reservation -> LibraryRecord (final)

 Final computation:
   calculateFine() = daysLate * finePerDay

 All output concatenated with Student ID: 27852
*/

// ----------------- Custom Exception -----------------
class LibraryDataException extends Exception {
    public LibraryDataException(String msg) { super(msg); }
}

// ----------------- 1) Entity ------------------------
class Entity {
    private int id;
    private String createdDate;
    private String updatedDate;

    public Entity(int id, String createdDate, String updatedDate) throws LibraryDataException {
        if (id <= 0) throw new LibraryDataException("id must be > 0");
        if (createdDate == null || createdDate.trim().isEmpty()) throw new LibraryDataException("createdDate required");
        if (updatedDate == null || updatedDate.trim().isEmpty()) throw new LibraryDataException("updatedDate required");
        this.id = id;
        this.createdDate = createdDate.trim();
        this.updatedDate = updatedDate.trim();
    }

    public int getId() { return id; }
    public String getCreatedDate() { return createdDate; }
    public String getUpdatedDate() { return updatedDate; }
}

// ----------------- 2) Library -----------------------
class Library extends Entity {
    private String libraryName;
    private String address;
    private String phone; // 10 digits

    private static final Pattern PHONE = Pattern.compile("\\d{10}");

    public Library(int id, String createdDate, String updatedDate,
                   String libraryName, String address, String phone) throws LibraryDataException {
        super(id, createdDate, updatedDate);
        if (libraryName == null || libraryName.trim().isEmpty()) throw new LibraryDataException("libraryName required");
        if (address == null || address.trim().isEmpty()) throw new LibraryDataException("address required");
        if (phone == null || !PHONE.matcher(phone.trim()).matches()) throw new LibraryDataException("phone must be 10 digits");
        this.libraryName = libraryName.trim();
        this.address = address.trim();
        this.phone = phone.trim();
    }

    public String getLibraryName() { return libraryName; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
}

// ----------------- 3) Section -----------------------
class Section extends Library {
    private String sectionName;
    private String sectionCode;

    public Section(int id, String createdDate, String updatedDate,
                   String libraryName, String address, String phone,
                   String sectionName, String sectionCode) throws LibraryDataException {
        super(id, createdDate, updatedDate, libraryName, address, phone);
        if (sectionName == null || sectionName.trim().isEmpty()) throw new LibraryDataException("sectionName required");
        if (sectionCode == null || sectionCode.trim().isEmpty()) throw new LibraryDataException("sectionCode required");
        this.sectionName = sectionName.trim();
        this.sectionCode = sectionCode.trim();
    }

    public String getSectionName() { return sectionName; }
    public String getSectionCode() { return sectionCode; }
}

// ----------------- 4) Book --------------------------
class Book extends Section {
    private String title;
    private String isbn;
    private int totalCopies; // > 0

    public Book(int id, String createdDate, String updatedDate,
                String libraryName, String address, String phone,
                String sectionName, String sectionCode,
                String title, String isbn, int totalCopies) throws LibraryDataException {
        super(id, createdDate, updatedDate, libraryName, address, phone, sectionName, sectionCode);
        if (title == null || title.trim().isEmpty()) throw new LibraryDataException("title required");
        if (isbn == null || isbn.trim().isEmpty()) throw new LibraryDataException("isbn required");
        if (totalCopies <= 0) throw new LibraryDataException("totalCopies must be > 0");
        this.title = title.trim();
        this.isbn = isbn.trim();
        this.totalCopies = totalCopies;
    }

    public String getTitle() { return title; }
    public String getIsbn() { return isbn; }
    public int getTotalCopies() { return totalCopies; }
}

// ----------------- 5) Author ------------------------
class Author extends Book {
    private String authorName;

    public Author(int id, String createdDate, String updatedDate,
                  String libraryName, String address, String phone,
                  String sectionName, String sectionCode,
                  String title, String isbn, int totalCopies,
                  String authorName) throws LibraryDataException {
        super(id, createdDate, updatedDate, libraryName, address, phone,
                sectionName, sectionCode, title, isbn, totalCopies);
        if (authorName == null || authorName.trim().isEmpty()) throw new LibraryDataException("authorName required");
        this.authorName = authorName.trim();
    }

    public String getAuthorName() { return authorName; }
}

// ----------------- 6) Member ------------------------
class Member extends Author {
    private String memberName;
    private String memberEmail;
    private String contactNumber; // 10 digits

    private static final Pattern EMAIL = Pattern.compile("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern PHONE = Pattern.compile("\\d{10}");

    public Member(int id, String createdDate, String updatedDate,
                  String libraryName, String address, String phone,
                  String sectionName, String sectionCode,
                  String title, String isbn, int totalCopies,
                  String authorName,
                  String memberName, String memberEmail, String contactNumber) throws LibraryDataException {
        super(id, createdDate, updatedDate, libraryName, address, phone,
                sectionName, sectionCode, title, isbn, totalCopies, authorName);
        if (memberName == null || memberName.trim().isEmpty()) throw new LibraryDataException("memberName required");
        if (memberEmail == null || !EMAIL.matcher(memberEmail.trim()).matches()) throw new LibraryDataException("invalid memberEmail");
        if (contactNumber == null || !PHONE.matcher(contactNumber.trim()).matches()) throw new LibraryDataException("contactNumber must be 10 digits");
        this.memberName = memberName.trim();
        this.memberEmail = memberEmail.trim();
        this.contactNumber = contactNumber.trim();
    }

    public String getMemberName() { return memberName; }
    public String getMemberEmail() { return memberEmail; }
    public String getContactNumber() { return contactNumber; }
}

// ----------------- 7) Borrow ------------------------
class Borrow extends Member {
    private String borrowDate;
    private int borrowDays; // > 0

    public Borrow(int id, String createdDate, String updatedDate,
                  String libraryName, String address, String phone,
                  String sectionName, String sectionCode,
                  String title, String isbn, int totalCopies,
                  String authorName,
                  String memberName, String memberEmail, String contactNumber,
                  String borrowDate, int borrowDays) throws LibraryDataException {
        super(id, createdDate, updatedDate, libraryName, address, phone,
                sectionName, sectionCode, title, isbn, totalCopies, authorName,
                memberName, memberEmail, contactNumber);
        if (borrowDate == null || borrowDate.trim().isEmpty()) throw new LibraryDataException("borrowDate required");
        if (borrowDays <= 0) throw new LibraryDataException("borrowDays must be > 0");
        this.borrowDate = borrowDate.trim();
        this.borrowDays = borrowDays;
    }

    public String getBorrowDate() { return borrowDate; }
    public int getBorrowDays() { return borrowDays; }
}

// ----------------- 8) Return ------------------------
class Return extends Borrow {
    private String returnDate;
    private int daysLate; // >= 0

    public Return(int id, String createdDate, String updatedDate,
                  String libraryName, String address, String phone,
                  String sectionName, String sectionCode,
                  String title, String isbn, int totalCopies,
                  String authorName,
                  String memberName, String memberEmail, String contactNumber,
                  String borrowDate, int borrowDays,
                  String returnDate, int daysLate) throws LibraryDataException {
        super(id, createdDate, updatedDate, libraryName, address, phone,
                sectionName, sectionCode, title, isbn, totalCopies, authorName,
                memberName, memberEmail, contactNumber, borrowDate, borrowDays);
        if (returnDate == null || returnDate.trim().isEmpty()) throw new LibraryDataException("returnDate required");
        if (daysLate < 0) throw new LibraryDataException("daysLate must be >= 0");
        this.returnDate = returnDate.trim();
        this.daysLate = daysLate;
    }

    public String getReturnDate() { return returnDate; }
    public int getDaysLate() { return daysLate; }
}

// ----------------- 9) Reservation --------------------
class Reservation extends Return {
    private String reservationDate;
    private boolean active;

    public Reservation(int id, String createdDate, String updatedDate,
                       String libraryName, String address, String phone,
                       String sectionName, String sectionCode,
                       String title, String isbn, int totalCopies,
                       String authorName,
                       String memberName, String memberEmail, String contactNumber,
                       String borrowDate, int borrowDays,
                       String returnDate, int daysLate,
                       String reservationDate, boolean active) throws LibraryDataException {
        super(id, createdDate, updatedDate, libraryName, address, phone,
                sectionName, sectionCode, title, isbn, totalCopies, authorName,
                memberName, memberEmail, contactNumber, borrowDate, borrowDays, returnDate, daysLate);
        if (reservationDate == null || reservationDate.trim().isEmpty()) throw new LibraryDataException("reservationDate required");
        this.reservationDate = reservationDate.trim();
        this.active = active;
    }

    public String getReservationDate() { return reservationDate; }
    public boolean isActive() { return active; }
}

// ----------------- 10) LibraryRecord (final) ----------
final class LibraryRecord extends Reservation {
    private double finePerDay; // >= 0
    private double totalFine;  // computed

    public LibraryRecord(int id, String createdDate, String updatedDate,
                         String libraryName, String address, String phone,
                         String sectionName, String sectionCode,
                         String title, String isbn, int totalCopies,
                         String authorName,
                         String memberName, String memberEmail, String contactNumber,
                         String borrowDate, int borrowDays,
                         String returnDate, int daysLate,
                         String reservationDate, boolean active,
                         double finePerDay) throws LibraryDataException {
        super(id, createdDate, updatedDate, libraryName, address, phone,
                sectionName, sectionCode, title, isbn, totalCopies, authorName,
                memberName, memberEmail, contactNumber, borrowDate, borrowDays, returnDate, daysLate, reservationDate, active);
        if (finePerDay < 0) throw new LibraryDataException("finePerDay must be >= 0");
        this.finePerDay = finePerDay;
        this.totalFine = 0.0;
    }

    // final computation required by exercise
    public double calculateFine() throws LibraryDataException {
        double total = getDaysLate() * finePerDay;
        // no negative allowed; if zero late then total = 0
        if (total < 0) throw new LibraryDataException("Computed fine negative");
        this.totalFine = total;
        return total;
    }

    public double getFinePerDay() { return finePerDay; }
    public double getTotalFine() { return totalFine; }

    public void printSummary(String sid) {
        System.out.println("\n------ LIBRARY RECORD ------");
        System.out.println("Library: " + getLibraryName() + " | Address: " + getAddress());
        System.out.println("Section: " + getSectionName() + " (" + getSectionCode() + ")");
        System.out.println("Book: " + getTitle() + " | ISBN: " + getIsbn() + " | Copies: " + getTotalCopies());
        System.out.println("Author: " + getAuthorName());
        System.out.println("Member: " + getMemberName() + " | Email: " + getMemberEmail());
        System.out.println("Borrow Date: " + getBorrowDate() + " | Days Borrowed: " + getBorrowDays());
        System.out.println("Return Date: " + getReturnDate() + " | Days Late: " + getDaysLate());
        System.out.printf("Fine Per Day: %.2f\n", getFinePerDay());
        System.out.printf("Total Fine: %.2f | Student ID: %s\n", getTotalFine(), sid);
        System.out.println("Reservation Date: " + getReservationDate() + " | Active: " + isActive());
        System.out.println("-----------------------------");
    }
}

// ----------------- MAIN CLASS -------------------------
public class LibraryMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final String STUDENT_ID = "27852";

        try {
            // Entity & Library
            System.out.print("Enter Entity ID (int > 0): ");
            int id = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Enter Created Date (e.g. 2025-11-19): ");
            String createdDate = sc.nextLine();

            System.out.print("Enter Updated Date (e.g. 2025-11-19): ");
            String updatedDate = sc.nextLine();

            System.out.print("Enter Library Name: ");
            String libraryName = sc.nextLine();

            System.out.print("Enter Library Address: ");
            String address = sc.nextLine();

            System.out.print("Enter Library Phone (10 digits): ");
            String phone = sc.nextLine();

            // Section
            System.out.print("Enter Section Name: ");
            String sectionName = sc.nextLine();

            System.out.print("Enter Section Code: ");
            String sectionCode = sc.nextLine();

            // Book
            System.out.print("Enter Book Title: ");
            String title = sc.nextLine();

            System.out.print("Enter Book ISBN: ");
            String isbn = sc.nextLine();

            System.out.print("Enter Total Copies (int > 0): ");
            int totalCopies = Integer.parseInt(sc.nextLine().trim());

            // Author
            System.out.print("Enter Author Name: ");
            String authorName = sc.nextLine();

            // Member
            System.out.print("Enter Member Name: ");
            String memberName = sc.nextLine();

            System.out.print("Enter Member Email: ");
            String memberEmail = sc.nextLine();

            System.out.print("Enter Member Contact Number (10 digits): ");
            String contactNumber = sc.nextLine();

            // Borrow
            System.out.print("Enter Borrow Date: ");
            String borrowDate = sc.nextLine();

            System.out.print("Enter Borrow Days (int > 0): ");
            int borrowDays = Integer.parseInt(sc.nextLine().trim());

            // Return
            System.out.print("Enter Return Date: ");
            String returnDate = sc.nextLine();

            System.out.print("Enter Days Late (int >= 0): ");
            int daysLate = Integer.parseInt(sc.nextLine().trim());

            // Reservation
            System.out.print("Enter Reservation Date: ");
            String reservationDate = sc.nextLine();

            System.out.print("Is reservation active? (true/false): ");
            boolean active = Boolean.parseBoolean(sc.nextLine().trim());

            // Fine
            System.out.print("Enter Fine Per Day (double >= 0): ");
            double finePerDay = Double.parseDouble(sc.nextLine().trim());

            // Construct final object
            LibraryRecord record = new LibraryRecord(
                    id, createdDate, updatedDate,
                    libraryName, address, phone,
                    sectionName, sectionCode,
                    title, isbn, totalCopies,
                    authorName,
                    memberName, memberEmail, contactNumber,
                    borrowDate, borrowDays,
                    returnDate, daysLate,
                    reservationDate, active,
                    finePerDay
            );

            // Compute and print
            record.calculateFine();
            System.out.println();
            record.printSummary(STUDENT_ID);

        } catch (LibraryDataException lde) {
            System.out.println("Validation error: " + lde.getMessage() + " | Student ID: 27852");
        } catch (NumberFormatException nfe) {
            System.out.println("Input parse error: " + nfe.getMessage() + " | Student ID: 27852");
        } catch (Exception ex) {
            System.out.println("Unexpected error: " + ex.getMessage() + " | Student ID: 27852");
            ex.printStackTrace();
        } finally {
            sc.close();
        }
    }
}
