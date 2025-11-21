package s27852.q6;

import java.util.Scanner;
import java.util.regex.Pattern;

/*
 Question 6 — Banking System
 Single-file implementation containing 10 classes:
 Entity -> Bank -> Account -> Customer -> Transaction -> Deposit -> Withdrawal -> Loan -> Payment -> AccountRecord (final)

 Final computation:
 - compute current account balance: currentBalance = initialBalance + depositAmount - withdrawalAmount
 - compute outstanding loan after payment: outstandingLoan = loanAmount - paymentAmount

 All output printed with Student ID: 27852
*/

// ------------------- Custom Exception -------------------
class BankDataException extends Exception {
    public BankDataException(String msg) { super(msg); }
}

// ------------------- 1) Entity --------------------------
class Entity {
    private int id;
    private String createdDate;
    private String updatedDate;

    public Entity(int id, String createdDate, String updatedDate) throws BankDataException {
        if (id <= 0) throw new BankDataException("id must be > 0");
        if (createdDate == null || createdDate.trim().isEmpty()) throw new BankDataException("createdDate required");
        if (updatedDate == null || updatedDate.trim().isEmpty()) throw new BankDataException("updatedDate required");
        this.id = id;
        this.createdDate = createdDate.trim();
        this.updatedDate = updatedDate.trim();
    }

    public int getId() { return id; }
    public String getCreatedDate() { return createdDate; }
    public String getUpdatedDate() { return updatedDate; }
}

// ------------------- 2) Bank ----------------------------
class Bank extends Entity {
    private String bankName;
    private String branch;
    private String phone;   // 10 digits
    private String email;

    private static final Pattern PHONE = Pattern.compile("\\d{10}");
    private static final Pattern EMAIL = Pattern.compile("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$");

    public Bank(int id, String createdDate, String updatedDate,
                String bankName, String branch, String phone, String email)
            throws BankDataException {
        super(id, createdDate, updatedDate);
        if (bankName == null || bankName.trim().isEmpty()) throw new BankDataException("bankName required");
        if (branch == null || branch.trim().isEmpty()) throw new BankDataException("branch required");
        if (phone == null || !PHONE.matcher(phone.trim()).matches()) throw new BankDataException("phone must be 10 digits");
        if (email == null || !EMAIL.matcher(email.trim()).matches()) throw new BankDataException("invalid email");
        this.bankName = bankName.trim();
        this.branch = branch.trim();
        this.phone = phone.trim();
        this.email = email.trim();
    }

    public String getBankName() { return bankName; }
    public String getBranch() { return branch; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
}

// ------------------- 3) Account -------------------------
class Account extends Bank {
    private String accountNumber;
    private String accountType; // e.g., Savings, Current
    private double initialBalance; // >= 0

    public Account(int id, String createdDate, String updatedDate,
                   String bankName, String branch, String phone, String email,
                   String accountNumber, String accountType, double initialBalance)
            throws BankDataException {
        super(id, createdDate, updatedDate, bankName, branch, phone, email);
        if (accountNumber == null || accountNumber.trim().isEmpty()) throw new BankDataException("accountNumber required");
        if (accountType == null || accountType.trim().isEmpty()) throw new BankDataException("accountType required");
        if (initialBalance < 0) throw new BankDataException("initialBalance must be >= 0");
        this.accountNumber = accountNumber.trim();
        this.accountType = accountType.trim();
        this.initialBalance = initialBalance;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getAccountType() { return accountType; }
    public double getInitialBalance() { return initialBalance; }
}

// ------------------- 4) Customer ------------------------
class Customer extends Account {
    private String customerName;
    private String customerEmail;
    private String contactNumber; // 10 digits

    private static final Pattern PHONE = Pattern.compile("\\d{10}");
    private static final Pattern EMAIL = Pattern.compile("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$");

    public Customer(int id, String createdDate, String updatedDate,
                    String bankName, String branch, String phone, String email,
                    String accountNumber, String accountType, double initialBalance,
                    String customerName, String customerEmail, String contactNumber)
            throws BankDataException {
        super(id, createdDate, updatedDate, bankName, branch, phone, email, accountNumber, accountType, initialBalance);
        if (customerName == null || customerName.trim().isEmpty()) throw new BankDataException("customerName required");
        if (customerEmail == null || !EMAIL.matcher(customerEmail.trim()).matches()) throw new BankDataException("invalid customerEmail");
        if (contactNumber == null || !PHONE.matcher(contactNumber.trim()).matches()) throw new BankDataException("contactNumber must be 10 digits");
        this.customerName = customerName.trim();
        this.customerEmail = customerEmail.trim();
        this.contactNumber = contactNumber.trim();
    }

    public String getCustomerName() { return customerName; }
    public String getCustomerEmail() { return customerEmail; }
    public String getContactNumber() { return contactNumber; }
}

// ------------------- 5) Transaction ---------------------
class Transaction extends Customer {
    private String transactionDate;

    public Transaction(int id, String createdDate, String updatedDate,
                       String bankName, String branch, String phone, String email,
                       String accountNumber, String accountType, double initialBalance,
                       String customerName, String customerEmail, String contactNumber,
                       String transactionDate)
            throws BankDataException {
        super(id, createdDate, updatedDate, bankName, branch, phone, email,
                accountNumber, accountType, initialBalance,
                customerName, customerEmail, contactNumber);
        if (transactionDate == null || transactionDate.trim().isEmpty()) throw new BankDataException("transactionDate required");
        this.transactionDate = transactionDate.trim();
    }

    public String getTransactionDate() { return transactionDate; }
}

// ------------------- 6) Deposit -------------------------
class Deposit extends Transaction {
    private double depositAmount; // >= 0

    public Deposit(int id, String createdDate, String updatedDate,
                   String bankName, String branch, String phone, String email,
                   String accountNumber, String accountType, double initialBalance,
                   String customerName, String customerEmail, String contactNumber,
                   String transactionDate,
                   double depositAmount)
            throws BankDataException {
        super(id, createdDate, updatedDate, bankName, branch, phone, email,
                accountNumber, accountType, initialBalance,
                customerName, customerEmail, contactNumber, transactionDate);
        if (depositAmount < 0) throw new BankDataException("depositAmount must be >= 0");
        this.depositAmount = depositAmount;
    }

    public double getDepositAmount() { return depositAmount; }
}

// ------------------- 7) Withdrawal ----------------------
class Withdrawal extends Deposit {
    private double withdrawalAmount; // >= 0

    public Withdrawal(int id, String createdDate, String updatedDate,
                      String bankName, String branch, String phone, String email,
                      String accountNumber, String accountType, double initialBalance,
                      String customerName, String customerEmail, String contactNumber,
                      String transactionDate,
                      double depositAmount,
                      double withdrawalAmount)
            throws BankDataException {
        super(id, createdDate, updatedDate, bankName, branch, phone, email,
                accountNumber, accountType, initialBalance,
                customerName, customerEmail, contactNumber, transactionDate, depositAmount);
        if (withdrawalAmount < 0) throw new BankDataException("withdrawalAmount must be >= 0");
        this.withdrawalAmount = withdrawalAmount;
    }

    public double getWithdrawalAmount() { return withdrawalAmount; }
}

// ------------------- 8) Loan ----------------------------
class Loan extends Withdrawal {
    private double loanAmount; // >= 0

    public Loan(int id, String createdDate, String updatedDate,
                String bankName, String branch, String phone, String email,
                String accountNumber, String accountType, double initialBalance,
                String customerName, String customerEmail, String contactNumber,
                String transactionDate,
                double depositAmount,
                double withdrawalAmount,
                double loanAmount)
            throws BankDataException {
        super(id, createdDate, updatedDate, bankName, branch, phone, email,
                accountNumber, accountType, initialBalance,
                customerName, customerEmail, contactNumber, transactionDate, depositAmount, withdrawalAmount);
        if (loanAmount < 0) throw new BankDataException("loanAmount must be >= 0");
        this.loanAmount = loanAmount;
    }

    public double getLoanAmount() { return loanAmount; }
}

// ------------------- 9) Payment -------------------------
class Payment extends Loan {
    private double paymentAmount; // >= 0, applied to loan

    public Payment(int id, String createdDate, String updatedDate,
                   String bankName, String branch, String phone, String email,
                   String accountNumber, String accountType, double initialBalance,
                   String customerName, String customerEmail, String contactNumber,
                   String transactionDate,
                   double depositAmount,
                   double withdrawalAmount,
                   double loanAmount,
                   double paymentAmount)
            throws BankDataException {
        super(id, createdDate, updatedDate, bankName, branch, phone, email,
                accountNumber, accountType, initialBalance,
                customerName, customerEmail, contactNumber, transactionDate, depositAmount, withdrawalAmount, loanAmount);
        if (paymentAmount < 0) throw new BankDataException("paymentAmount must be >= 0");
        if (paymentAmount > loanAmount) throw new BankDataException("paymentAmount cannot exceed loanAmount");
        this.paymentAmount = paymentAmount;
    }

    public double getPaymentAmount() { return paymentAmount; }
}

// ------------------- 10) AccountRecord (final) -----------
final class AccountRecord extends Payment {

    public AccountRecord(int id, String createdDate, String updatedDate,
                         String bankName, String branch, String phone, String email,
                         String accountNumber, String accountType, double initialBalance,
                         String customerName, String customerEmail, String contactNumber,
                         String transactionDate,
                         double depositAmount,
                         double withdrawalAmount,
                         double loanAmount,
                         double paymentAmount)
            throws BankDataException {
        super(id, createdDate, updatedDate, bankName, branch, phone, email,
                accountNumber, accountType, initialBalance,
                customerName, customerEmail, contactNumber,
                transactionDate, depositAmount, withdrawalAmount, loanAmount, paymentAmount);
    }

    // compute account balances:
    // currentBalance = initialBalance + depositAmount - withdrawalAmount
    // outstandingLoan = loanAmount - paymentAmount
    public double[] generateAccountSummary() throws BankDataException {
        double currentBalance = getInitialBalance() + getDepositAmount() - getWithdrawalAmount();
        // currentBalance must be >= 0 (bank may allow overdrafts, but we validate non-negative here)
        if (currentBalance < 0) throw new BankDataException("Resulting current balance is negative");

        double outstandingLoan = getLoanAmount() - getPaymentAmount();
        if (outstandingLoan < 0) outstandingLoan = 0; // safety

        return new double[] { currentBalance, outstandingLoan };
    }

    public void printSummary(String sid) {
        System.out.println("\n------- ACCOUNT SUMMARY -------");
        System.out.println("Bank: " + getBankName() + " | Branch: " + getBranch());
        System.out.println("Account No: " + getAccountNumber() + " | Type: " + getAccountType());
        System.out.println("Customer: " + getCustomerName() + " | Contact: " + getContactNumber());
        System.out.printf("Initial Balance: %.2f\n", getInitialBalance());
        System.out.printf("Total Deposits: %.2f\n", getDepositAmount());
        System.out.printf("Total Withdrawals: %.2f\n", getWithdrawalAmount());
        System.out.printf("Loan Amount: %.2f\n", getLoanAmount());
        System.out.printf("Payment to Loan: %.2f\n", getPaymentAmount());
        System.out.println("(Student ID: " + sid + ")");
        System.out.println("-------------------------------");
    }
}

// ------------------- MAIN CLASS ---------------------------
public class BankSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final String SID = "27852";

        try {
            // Entity & Bank
            System.out.print("Enter Entity ID (int > 0): ");
            int id = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Enter Created Date (e.g. 2025-11-19): ");
            String createdDate = sc.nextLine().trim();

            System.out.print("Enter Updated Date (e.g. 2025-11-19): ");
            String updatedDate = sc.nextLine().trim();

            System.out.print("Enter Bank Name: ");
            String bankName = sc.nextLine().trim();

            System.out.print("Enter Branch Name: ");
            String branch = sc.nextLine().trim();

            System.out.print("Enter Bank Phone (10 digits): ");
            String phone = sc.nextLine().trim();

            System.out.print("Enter Bank Email: ");
            String email = sc.nextLine().trim();

            // Account
            System.out.print("Enter Account Number: ");
            String accountNumber = sc.nextLine().trim();

            System.out.print("Enter Account Type (Savings/Current): ");
            String accountType = sc.nextLine().trim();

            System.out.print("Enter Initial Balance (double >= 0): ");
            double initialBalance = Double.parseDouble(sc.nextLine().trim());

            // Customer
            System.out.print("Enter Customer Name: ");
            String customerName = sc.nextLine().trim();

            System.out.print("Enter Customer Email: ");
            String customerEmail = sc.nextLine().trim();

            System.out.print("Enter Customer Contact Number (10 digits): ");
            String contactNumber = sc.nextLine().trim();

            // Transaction
            System.out.print("Enter Transaction Date: ");
            String transactionDate = sc.nextLine().trim();

            // Deposit
            System.out.print("Enter Deposit Amount (double >= 0): ");
            double depositAmount = Double.parseDouble(sc.nextLine().trim());

            // Withdrawal
            System.out.print("Enter Withdrawal Amount (double >= 0): ");
            double withdrawalAmount = Double.parseDouble(sc.nextLine().trim());

            // Loan
            System.out.print("Enter Loan Amount (double >= 0): ");
            double loanAmount = Double.parseDouble(sc.nextLine().trim());

            // Payment (toward loan)
            System.out.print("Enter Payment Amount (double >= 0, <= loan): ");
            double paymentAmount = Double.parseDouble(sc.nextLine().trim());

            // Construct final object (validations inside constructors)
            AccountRecord record = new AccountRecord(
                    id, createdDate, updatedDate,
                    bankName, branch, phone, email,
                    accountNumber, accountType, initialBalance,
                    customerName, customerEmail, contactNumber,
                    transactionDate,
                    depositAmount,
                    withdrawalAmount,
                    loanAmount,
                    paymentAmount
            );

            // Compute summary
            double[] summary = record.generateAccountSummary();
            double currentBalance = summary[0];
            double outstandingLoan = summary[1];

            // Print details
            record.printSummary(SID);
            System.out.printf("Current Balance: %.2f | Outstanding Loan: %.2f | Student ID: %s\n",
                    currentBalance, outstandingLoan, SID);

        } catch (BankDataException bde) {
            System.out.println("Validation error: " + bde.getMessage() + " | Student ID: 27852");
        } catch (NumberFormatException nfe) {
            System.out.println("Input error (number expected): " + nfe.getMessage() + " | Student ID: 27852");
        } catch (Exception ex) {
            System.out.println("Unexpected error: " + ex.getMessage() + " | Student ID: 27852");
        } finally {
            sc.close();
        }
    }
}
