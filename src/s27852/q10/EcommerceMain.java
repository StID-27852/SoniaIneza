package s27852.q10;

import java.util.Scanner;
import java.util.regex.Pattern;

/*
 Question 10 — E-Commerce System
 Single-file implementation with 10 classes:
 Entity -> Store -> Category -> Product -> User -> Cart -> Order -> Payment -> Shipment -> EcommerceRecord (final)

 Final computation:
   calculateTotal() = productTotal + shippingCost + tax

 All printed output concatenated with Student ID: 27852
 Reference: /mnt/data/OOP EXERCISE.pdf
*/

// ---------------- Custom Exception ----------------
class EcommerceDataException extends Exception {
    public EcommerceDataException(String msg) { super(msg); }
}

// ---------------- 1) Entity -----------------------
class Entity {
    private int id;
    private String createdDate;
    private String updatedDate;

    public Entity(int id, String createdDate, String updatedDate) throws EcommerceDataException {
        if (id <= 0) throw new EcommerceDataException("id must be > 0");
        if (createdDate == null || createdDate.trim().isEmpty()) throw new EcommerceDataException("createdDate required");
        if (updatedDate == null || updatedDate.trim().isEmpty()) throw new EcommerceDataException("updatedDate required");
        this.id = id;
        this.createdDate = createdDate.trim();
        this.updatedDate = updatedDate.trim();
    }

    public int getId() { return id; }
    public String getCreatedDate() { return createdDate; }
    public String getUpdatedDate() { return updatedDate; }
}

// ---------------- 2) Store ------------------------
class Store extends Entity {
    private String storeName;
    private String location;
    private String contactNumber; // 10 digits

    private static final Pattern PHONE = Pattern.compile("\\d{10}");

    public Store(int id, String createdDate, String updatedDate,
                 String storeName, String location, String contactNumber) throws EcommerceDataException {
        super(id, createdDate, updatedDate);
        if (storeName == null || storeName.trim().isEmpty()) throw new EcommerceDataException("storeName required");
        if (location == null || location.trim().isEmpty()) throw new EcommerceDataException("location required");
        if (contactNumber == null || !PHONE.matcher(contactNumber.trim()).matches())
            throw new EcommerceDataException("contactNumber must be 10 digits");
        this.storeName = storeName.trim();
        this.location = location.trim();
        this.contactNumber = contactNumber.trim();
    }

    public String getStoreName() { return storeName; }
    public String getLocation() { return location; }
    public String getContactNumber() { return contactNumber; }
}

// ---------------- 3) Category ---------------------
class Category extends Store {
    private String categoryName;

    public Category(int id, String createdDate, String updatedDate,
                    String storeName, String location, String contactNumber,
                    String categoryName) throws EcommerceDataException {
        super(id, createdDate, updatedDate, storeName, location, contactNumber);
        if (categoryName == null || categoryName.trim().isEmpty()) throw new EcommerceDataException("categoryName required");
        this.categoryName = categoryName.trim();
    }

    public String getCategoryName() { return categoryName; }
}

// ---------------- 4) Product ----------------------
class Product extends Category {
    private String productName;
    private String sku;
    private double price; // > 0
    private int quantityAvailable; // >= 0

    public Product(int id, String createdDate, String updatedDate,
                   String storeName, String location, String contactNumber,
                   String categoryName,
                   String productName, String sku, double price, int quantityAvailable) throws EcommerceDataException {
        super(id, createdDate, updatedDate, storeName, location, contactNumber, categoryName);
        if (productName == null || productName.trim().isEmpty()) throw new EcommerceDataException("productName required");
        if (sku == null || sku.trim().isEmpty()) throw new EcommerceDataException("sku required");
        if (price <= 0) throw new EcommerceDataException("price must be > 0");
        if (quantityAvailable < 0) throw new EcommerceDataException("quantityAvailable must be >= 0");
        this.productName = productName.trim();
        this.sku = sku.trim();
        this.price = price;
        this.quantityAvailable = quantityAvailable;
    }

    public String getProductName() { return productName; }
    public String getSku() { return sku; }
    public double getPrice() { return price; }
    public int getQuantityAvailable() { return quantityAvailable; }
}

// ---------------- 5) User -------------------------
class User extends Product {
    private String userName;
    private String userEmail;

    private static final Pattern EMAIL = Pattern.compile("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$");

    public User(int id, String createdDate, String updatedDate,
                String storeName, String location, String contactNumber,
                String categoryName,
                String productName, String sku, double price, int quantityAvailable,
                String userName, String userEmail) throws EcommerceDataException {
        super(id, createdDate, updatedDate, storeName, location, contactNumber, categoryName, productName, sku, price, quantityAvailable);
        if (userName == null || userName.trim().isEmpty()) throw new EcommerceDataException("userName required");
        if (userEmail == null || !EMAIL.matcher(userEmail.trim()).matches()) throw new EcommerceDataException("invalid userEmail");
        this.userName = userName.trim();
        this.userEmail = userEmail.trim();
    }

    public String getUserName() { return userName; }
    public String getUserEmail() { return userEmail; }
}

// ---------------- 6) Cart -------------------------
class Cart extends User {
    private int quantityRequested; // > 0

    public Cart(int id, String createdDate, String updatedDate,
                String storeName, String location, String contactNumber,
                String categoryName,
                String productName, String sku, double price, int quantityAvailable,
                String userName, String userEmail,
                int quantityRequested) throws EcommerceDataException {
        super(id, createdDate, updatedDate, storeName, location, contactNumber,
                categoryName, productName, sku, price, quantityAvailable, userName, userEmail);
        if (quantityRequested <= 0) throw new EcommerceDataException("quantityRequested must be > 0");
        if (quantityRequested > getQuantityAvailable()) throw new EcommerceDataException("Not enough product quantity available");
        this.quantityRequested = quantityRequested;
    }

    public int getQuantityRequested() { return quantityRequested; }
    public double getProductTotal() { return getPrice() * quantityRequested; }
}

// ---------------- 7) Order ------------------------
class Order extends Cart {
    private String orderDate;

    public Order(int id, String createdDate, String updatedDate,
                 String storeName, String location, String contactNumber,
                 String categoryName,
                 String productName, String sku, double price, int quantityAvailable,
                 String userName, String userEmail,
                 int quantityRequested,
                 String orderDate) throws EcommerceDataException {
        super(id, createdDate, updatedDate, storeName, location, contactNumber,
                categoryName, productName, sku, price, quantityAvailable, userName, userEmail, quantityRequested);
        if (orderDate == null || orderDate.trim().isEmpty()) throw new EcommerceDataException("orderDate required");
        this.orderDate = orderDate.trim();
    }

    public String getOrderDate() { return orderDate; }
}

// ---------------- 8) Payment ----------------------
class Payment extends Order {
    private String paymentMethod;
    private double amountPaid; // >= 0

    public Payment(int id, String createdDate, String updatedDate,
                   String storeName, String location, String contactNumber,
                   String categoryName,
                   String productName, String sku, double price, int quantityAvailable,
                   String userName, String userEmail,
                   int quantityRequested,
                   String orderDate,
                   String paymentMethod, double amountPaid) throws EcommerceDataException {
        super(id, createdDate, updatedDate, storeName, location, contactNumber,
                categoryName, productName, sku, price, quantityAvailable, userName, userEmail, quantityRequested, orderDate);
        if (paymentMethod == null || paymentMethod.trim().isEmpty()) throw new EcommerceDataException("paymentMethod required");
        if (amountPaid < 0) throw new EcommerceDataException("amountPaid must be >= 0");
        this.paymentMethod = paymentMethod.trim();
        this.amountPaid = amountPaid;
    }

    public String getPaymentMethod() { return paymentMethod; }
    public double getAmountPaid() { return amountPaid; }
}

// ---------------- 9) Shipment ---------------------
class Shipment extends Payment {
    private String shippingAddress;
    private double shippingCost; // >= 0

    public Shipment(int id, String createdDate, String updatedDate,
                    String storeName, String location, String contactNumber,
                    String categoryName,
                    String productName, String sku, double price, int quantityAvailable,
                    String userName, String userEmail,
                    int quantityRequested,
                    String orderDate,
                    String paymentMethod, double amountPaid,
                    String shippingAddress, double shippingCost) throws EcommerceDataException {
        super(id, createdDate, updatedDate, storeName, location, contactNumber,
                categoryName, productName, sku, price, quantityAvailable, userName, userEmail, quantityRequested, orderDate, paymentMethod, amountPaid);
        if (shippingAddress == null || shippingAddress.trim().isEmpty()) throw new EcommerceDataException("shippingAddress required");
        if (shippingCost < 0) throw new EcommerceDataException("shippingCost must be >= 0");
        this.shippingAddress = shippingAddress.trim();
        this.shippingCost = shippingCost;
    }

    public String getShippingAddress() { return shippingAddress; }
    public double getShippingCost() { return shippingCost; }
}

// ---------------- 10) FINAL CLASS ------------------
final class EcommerceRecord extends Shipment {
    private double tax; // >= 0
    private double totalAmount; // computed

    public EcommerceRecord(int id, String createdDate, String updatedDate,
                           String storeName, String location, String contactNumber,
                           String categoryName,
                           String productName, String sku, double price, int quantityAvailable,
                           String userName, String userEmail,
                           int quantityRequested,
                           String orderDate,
                           String paymentMethod, double amountPaid,
                           String shippingAddress, double shippingCost,
                           double tax) throws EcommerceDataException {
        super(id, createdDate, updatedDate, storeName, location, contactNumber,
                categoryName, productName, sku, price, quantityAvailable, userName, userEmail, quantityRequested,
                orderDate, paymentMethod, amountPaid, shippingAddress, shippingCost);
        if (tax < 0) throw new EcommerceDataException("tax must be >= 0");
        this.tax = tax;
        this.totalAmount = 0.0;
    }

    // calculateTotal() = productTotal + shippingCost + tax
    public double calculateTotal() throws EcommerceDataException {
        double productTotal = getProductTotal();
        double shipping = getShippingCost();
        double total = productTotal + shipping + tax;
        if (total <= 0) throw new EcommerceDataException("Total amount must be > 0");
        this.totalAmount = total;
        return total;
    }

    public double getTax() { return tax; }
    public double getTotalAmount() { return totalAmount; }

    public void printSummary(String sid) {
        System.out.println("\n----- E-COMMERCE ORDER SUMMARY -----");
        System.out.println("Store: " + getStoreName() + " | Location: " + getLocation());
        System.out.println("Customer: " + getUserName() + " | Email: " + getUserEmail());
        System.out.println("Product: " + getProductName() + " | SKU: " + getSku());
        System.out.printf("Unit Price: %.2f | Quantity: %d\n", getPrice(), getQuantityRequested());
        System.out.printf("Product Total: %.2f\n", getProductTotal());
        System.out.printf("Shipping Cost: %.2f\n", getShippingCost());
        System.out.printf("Tax: %.2f\n", getTax());
        System.out.printf("Total Amount: %.2f | Student ID: %s\n", getTotalAmount(), sid);
        System.out.println("Shipping Address: " + getShippingAddress());
        System.out.println("Payment Method: " + getPaymentMethod() + " | Amount Paid: " + getAmountPaid());
        System.out.println("-------------------------------------");
    }
}

// -------------------- MAIN CLASS --------------------
public class EcommerceMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final String SID = "27852";

        try {
            // Entity & Store
            System.out.print("Enter Entity ID (int > 0): ");
            int id = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Enter Created Date: ");
            String created = sc.nextLine();

            System.out.print("Enter Updated Date: ");
            String updated = sc.nextLine();

            System.out.print("Enter Store Name: ");
            String storeName = sc.nextLine();

            System.out.print("Enter Store Location: ");
            String location = sc.nextLine();

            System.out.print("Enter Store Contact Number (10 digits): ");
            String contactNumber = sc.nextLine();

            // Category
            System.out.print("Enter Category Name: ");
            String categoryName = sc.nextLine();

            // Product
            System.out.print("Enter Product Name: ");
            String productName = sc.nextLine();

            System.out.print("Enter SKU: ");
            String sku = sc.nextLine();

            System.out.print("Enter Unit Price (double > 0): ");
            double price = Double.parseDouble(sc.nextLine().trim());

            System.out.print("Enter Quantity Available (int >= 0): ");
            int quantityAvailable = Integer.parseInt(sc.nextLine().trim());

            // User
            System.out.print("Enter User Name: ");
            String userName = sc.nextLine();

            System.out.print("Enter User Email: ");
            String userEmail = sc.nextLine();

            // Cart
            System.out.print("Enter Quantity to Purchase (int > 0): ");
            int quantityRequested = Integer.parseInt(sc.nextLine().trim());

            // Order
            System.out.print("Enter Order Date: ");
            String orderDate = sc.nextLine();

            // Payment
            System.out.print("Enter Payment Method: ");
            String paymentMethod = sc.nextLine();

            System.out.print("Enter Amount Paid (double >= 0): ");
            double amountPaid = Double.parseDouble(sc.nextLine().trim());

            // Shipment
            System.out.print("Enter Shipping Address: ");
            String shippingAddress = sc.nextLine();

            System.out.print("Enter Shipping Cost (double >= 0): ");
            double shippingCost = Double.parseDouble(sc.nextLine().trim());

            // Tax
            System.out.print("Enter Tax (double >= 0): ");
            double tax = Double.parseDouble(sc.nextLine().trim());

            // Construct final object (validations inside constructors)
            EcommerceRecord rec = new EcommerceRecord(
                    id, created, updated,
                    storeName, location, contactNumber,
                    categoryName,
                    productName, sku, price, quantityAvailable,
                    userName, userEmail,
                    quantityRequested,
                    orderDate,
                    paymentMethod, amountPaid,
                    shippingAddress, shippingCost,
                    tax
            );

            // Calculate total and print
            rec.calculateTotal();
            System.out.println();
            rec.printSummary(SID);

        } catch (EcommerceDataException ede) {
            System.out.println("Validation error: " + ede.getMessage() + " | Student ID: 27852");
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
