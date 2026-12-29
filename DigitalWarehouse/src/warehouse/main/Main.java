package warehouse.main;

import java.util.Scanner;

import warehouse.model.User;
import warehouse.model.Product;
import warehouse.model.Supplier;

import warehouse.service.AuthService;
import warehouse.service.InventoryService;
import warehouse.service.SupplierService;
import warehouse.service.StockService;
import warehouse.service.PurchaseOrderService;
import warehouse.service.ReportService;

import warehouse.util.FileHandler;
import warehouse.util.IDGenerator;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        FileHandler.initializeFiles();
        IDGenerator.initializeCounters();
        
        System.out.println("Project Folder: " + System.getProperty("user.dir"));

        AuthService authService = new AuthService();
        InventoryService inventoryService = new InventoryService();
        SupplierService supplierService = new SupplierService();

        StockService stockService =
                new StockService(inventoryService);

        PurchaseOrderService purchaseOrderService =
                new PurchaseOrderService(
                        inventoryService,
                        supplierService,
                        stockService
                );

        ReportService reportService =
                new ReportService(
                        inventoryService,
                        supplierService
                );

        System.out.println("\n==========================================");
        System.out.println("       DIGITAL WAREHOUSE MANAGEMENT");
        System.out.println("==========================================");

        while (true) {

            login(
                authService,
                inventoryService,
                supplierService,
                stockService,
                purchaseOrderService,
                reportService
            );

        }
    }


    private static void login(
            AuthService authService,
            InventoryService inventoryService,
            SupplierService supplierService,
            StockService stockService,
            PurchaseOrderService purchaseOrderService,
            ReportService reportService) {

        int attempts = 3;

        while (attempts > 0) {

            System.out.println("\n------------- LOGIN -------------");

            String username = readText("Username: ");
            String password = readText("Password: ");

            User user = authService.login(username, password);

            if (user != null) {

                System.out.println("\nLogin Successful!");
                System.out.println("Welcome, " + user.getUsername());
                System.out.println("Role: " + user.getRole());

                showDashboard(
                        user,
                        authService,
                        inventoryService,
                        supplierService,
                        stockService,
                        purchaseOrderService,
                        reportService
                );

                return;

            } else {

                attempts--;

                System.out.println("Invalid username or password.");
                System.out.println("Attempts remaining: " + attempts);
            }
        }

        System.out.println("\nToo many failed attempts.");
        System.out.println("Application closed.");
    }


    private static void showDashboard(
            User user,
            AuthService authService,
            InventoryService inventoryService,
            SupplierService supplierService,
            StockService stockService,
            PurchaseOrderService purchaseOrderService,
            ReportService reportService) {

        String role = user.getRole().toUpperCase();

        switch (role) {

            case "ADMIN":

                adminDashboard(
                        user,
                        authService,
                        inventoryService,
                        supplierService,
                        stockService,
                        purchaseOrderService,
                        reportService
                );
                break;

            case "MANAGER":

                managerDashboard(
                        user,
                        inventoryService,
                        supplierService,
                        stockService,
                        purchaseOrderService,
                        reportService
                );
                break;

            case "STAFF":

                staffDashboard(
                        user,
                        inventoryService,
                        stockService
                );
                break;

            default:
                System.out.println("Invalid user role.");
        }
    }


    private static void adminDashboard(
            User user,
            AuthService authService,
            InventoryService inventoryService,
            SupplierService supplierService,
            StockService stockService,
            PurchaseOrderService purchaseOrderService,
            ReportService reportService) {

        int choice;

        do {

            System.out.println("\n==========================================");
            System.out.println("             ADMIN DASHBOARD");
            System.out.println("==========================================");
            System.out.println("1. Manage Users");
            System.out.println("2. Manage Products");
            System.out.println("3. Manage Suppliers");
            System.out.println("4. Purchase Orders");
            System.out.println("5. Stock Management");
            System.out.println("6. Reports");
            System.out.println("7. Logout");
            System.out.println("==========================================");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    manageUsers(authService);
                    break;

                case 2:
                    manageProducts(inventoryService, true);
                    break;

                case 3:
                    manageSuppliers(supplierService, true);
                    break;

                case 4:
                    purchaseOrderMenu(user, purchaseOrderService);
                    break;

                case 5:
                    stockMenu(user, inventoryService, stockService);
                    break;

                case 6:
                    reportMenu(reportService);
                    break;

                case 7:
                    System.out.println("\nLogging out...");

                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }

                    System.out.println("Logged out successfully!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);
    }


    private static void managerDashboard(
            User user,
            InventoryService inventoryService,
            SupplierService supplierService,
            StockService stockService,
            PurchaseOrderService purchaseOrderService,
            ReportService reportService) {

        int choice;

        do {

            System.out.println("\n==========================================");
            System.out.println("            MANAGER DASHBOARD");
            System.out.println("==========================================");
            System.out.println("1. Manage Products");
            System.out.println("2. Manage Suppliers");
            System.out.println("3. Purchase Orders");
            System.out.println("4. Stock Management");
            System.out.println("5. Reports");
            System.out.println("6. Logout");
            System.out.println("==========================================");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    manageProducts(inventoryService, false);
                    break;

                case 2:
                    manageSuppliers(supplierService, false);
                    break;

                case 3:
                    purchaseOrderMenu(user, purchaseOrderService);
                    break;

                case 4:
                    stockMenu(user, inventoryService, stockService);
                    break;

                case 5:
                    reportMenu(reportService);
                    break;

                case 6:
                    System.out.println("Logging out...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }


    private static void staffDashboard(
            User user,
            InventoryService inventoryService,
            StockService stockService) {

        int choice;

        do {

            System.out.println("\n==========================================");
            System.out.println("             STAFF DASHBOARD");
            System.out.println("==========================================");
            System.out.println("1. View Products");
            System.out.println("2. Search Product");
            System.out.println("3. Stock IN");
            System.out.println("4. Stock OUT");
            System.out.println("5. View Transactions");
            System.out.println("6. Logout");
            System.out.println("==========================================");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    inventoryService.displayAllProducts();
                    break;

                case 2:
                    searchProduct(inventoryService);
                    break;

                case 3:
                    performStockIn(user, inventoryService, stockService);
                    break;

                case 4:
                    performStockOut(user, inventoryService, stockService);
                    break;

                case 5:
                    stockService.displayTransactions();
                    break;

                case 6:
                    System.out.println("Logging out...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    private static void manageUsers(AuthService authService) {

        int choice;

        do {

            System.out.println("\n------------- USER MANAGEMENT -------------");
            System.out.println("1. Register New User");
            System.out.println("2. View All Users");
            System.out.println("3. Back");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:

                    String username = readText("Username: ");
                    String password = readText("Password: ");
                    String role = readText(
                            "Role (ADMIN/MANAGER/STAFF): "
                    );

                    authService.registerUser(
                            username,
                            password,
                            role
                    );
                    break;

                case 2:
                    authService.displayAllUsers();
                    break;

                case 3:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 3);
    }

    private static void manageProducts(
            InventoryService inventoryService,
            boolean isAdmin) {

        int choice;

        do {

            System.out.println("\n------------- PRODUCT MANAGEMENT -------------");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product by ID");
            System.out.println("4. Search Product by Name");
            System.out.println("5. Update Product");
            System.out.println("6. Delete Product");
            System.out.println("7. View Low Stock Products");
            System.out.println("8. Back");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addProduct(inventoryService);
                    break;

                case 2:
                    inventoryService.displayAllProducts();
                    break;

                case 3:
                    searchProduct(inventoryService);
                    break;

                case 4:

                    String searchName = readText("Product Name: ");
                    inventoryService.searchByName(searchName);
                    break;

                case 5:
                    updateProduct(inventoryService);
                    break;

                case 6:

                    if (isAdmin) {

                        int deleteId = readInt("Product ID to delete: ");
                        inventoryService.deleteProduct(deleteId);

                    } else {

                        System.out.println("Access denied. Admin only.");
                    }
                    break;

                case 7:
                    inventoryService.displayLowStockProducts();
                    break;

                case 8:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);
    }

    private static void addProduct(
            InventoryService inventoryService) {

        System.out.println("\n--------- ADD PRODUCT ---------");

        String name = readText("Product Name: ");
        String category = readText("Category: ");
        double price = readDouble("Price: ");
        int quantity = readInt("Quantity: ");
        int minimumStock = readInt("Minimum Stock: ");
        String location = readText("Storage Location: ");
        String expiryDate = readText("Expiry Date (YYYY-MM-DD): ");

        inventoryService.addProduct(
                name,
                category,
                price,
                quantity,
                minimumStock,
                location,
                expiryDate
        );
    }

    private static void searchProduct(
            InventoryService inventoryService) {

        int id = readInt("Enter Product ID: ");

        Product product = inventoryService.searchById(id);

        if (product != null) {
            product.displayProduct();
        } else {
            System.out.println("Product not found.");
        }
    }

    private static void updateProduct(
            InventoryService inventoryService) {

        int id = readInt("Product ID: ");

        String name = readText("New Product Name: ");
        String category = readText("New Category: ");
        double price = readDouble("New Price: ");
        int minimumStock = readInt("New Minimum Stock: ");
        String location = readText("New Location: ");
        String expiryDate = readText("New Expiry Date: ");

        inventoryService.updateProduct(
                id,
                name,
                category,
                price,
                minimumStock,
                location,
                expiryDate
        );
    }

    private static void manageSuppliers(
            SupplierService supplierService,
            boolean isAdmin) {

        int choice;

        do {

            System.out.println("\n------------- SUPPLIER MANAGEMENT -------------");
            System.out.println("1. Add Supplier");
            System.out.println("2. View All Suppliers");
            System.out.println("3. Search Supplier");
            System.out.println("4. Update Supplier");
            System.out.println("5. Delete Supplier");
            System.out.println("6. Back");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:

                    String name = readText("Supplier Name: ");
                    String contact = readText("Contact Person: ");
                    String phone = readText("Phone Number: ");
                    String email = readText("Email: ");
                    String address = readText("Address: ");

                    supplierService.addSupplier(
                            name,
                            contact,
                            phone,
                            email,
                            address
                    );
                    break;

                case 2:
                    supplierService.displayAllSuppliers();
                    break;

                case 3:

                    int searchId = readInt("Supplier ID: ");

                    Supplier supplier =
                            supplierService.searchSupplierById(searchId);

                    if (supplier != null) {
                        supplier.displaySupplier();
                    } else {
                        System.out.println("Supplier not found.");
                    }
                    break;

                case 4:

                    int updateId = readInt("Supplier ID: ");

                    String newName = readText("New Supplier Name: ");
                    String newContact = readText("New Contact Person: ");
                    String newPhone = readText("New Phone Number: ");
                    String newEmail = readText("New Email: ");
                    String newAddress = readText("New Address: ");

                    supplierService.updateSupplier(
                            updateId,
                            newName,
                            newContact,
                            newPhone,
                            newEmail,
                            newAddress
                    );
                    break;

                case 5:

                    if (isAdmin) {

                        int deleteId = readInt("Supplier ID to delete: ");
                        supplierService.deleteSupplier(deleteId);

                    } else {

                        System.out.println("Access denied. Admin only.");
                    }
                    break;

                case 6:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    private static void purchaseOrderMenu(
            User user,
            PurchaseOrderService purchaseOrderService) {

        int choice;

        do {

            System.out.println("\n------------- PURCHASE ORDERS -------------");
            System.out.println("1. Create Purchase Order");
            System.out.println("2. View All Orders");
            System.out.println("3. Approve Order");
            System.out.println("4. Reject Order");
            System.out.println("5. Receive Approved Order");
            System.out.println("6. Back");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:

                    int supplierId = readInt("Supplier ID: ");
                    int productId = readInt("Product ID: ");
                    int quantity = readInt("Order Quantity: ");
                    double amount = readDouble("Total Amount: ");

                    purchaseOrderService.createOrder(supplierId,
                            productId,
                            quantity,
                            amount
                    );
                    break;

                case 2:
                    purchaseOrderService.displayAllOrders();
                    break;

                case 3:
                    int approveId = readInt("Order ID to approve: ");
                    purchaseOrderService.updateOrderStatus(
                            approveId, "APPROVED"
                    );
                    break;

                case 4:
                    int rejectId = readInt("Order ID to reject: ");
                    purchaseOrderService.updateOrderStatus(
                            rejectId, "REJECTED"
                    );
                    break;

                case 5:
                    int receiveId = readInt("Order ID to receive: ");
                    purchaseOrderService.receiveOrder(
                            receiveId, user.getUsername()
                    );
                    break;

                case 6:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    private static void stockMenu(
            User user,
            InventoryService inventoryService,
            StockService stockService) {

        int choice;

        do {
            System.out.println("\n------------- STOCK MANAGEMENT -------------");
            System.out.println("1. View Products");
            System.out.println("2. Stock IN");
            System.out.println("3. Stock OUT");
            System.out.println("4. View Transactions");
            System.out.println("5. Back");

            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    inventoryService.displayAllProducts();
                    break;

                case 2:
                    performStockIn(user, inventoryService, stockService);
                    break;

                case 3:
                    performStockOut(user, inventoryService, stockService);
                    break;

                case 4:
                    stockService.displayTransactions();
                    break;

                case 5:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    private static void performStockIn(
            User user,
            InventoryService inventoryService,
            StockService stockService) {

        inventoryService.displayAllProducts();

        int productId = readInt("Product ID: ");
        int quantity = readInt("Quantity to add: ");
        String remarks = readText("Remarks: ");

        stockService.stockIn(
                productId, quantity, user.getUsername(), remarks
        );
    }

    private static void performStockOut(
            User user,
            InventoryService inventoryService,
            StockService stockService) {

        inventoryService.displayAllProducts();

        int productId = readInt("Product ID: ");
        int quantity = readInt("Quantity to dispatch: ");
        String remarks = readText("Remarks: ");

        stockService.stockOut(
                productId, quantity, user.getUsername(), remarks
        );
    }

    private static void reportMenu(ReportService reportService) {

        int choice;

        do {
            System.out.println("\n------------- REPORTS -------------");
            System.out.println("1. Stock Summary");
            System.out.println("2. Inventory Valuation");
            System.out.println("3. Low Stock Report");
            System.out.println("4. Supplier Report");
            System.out.println("5. Transaction Report");
            System.out.println("6. Back");

            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    reportService.displayStockSummary();
                    break;

                case 2:
                    reportService.displayInventoryValuation();
                    break;

                case 3:
                    reportService.displayLowStockReport();
                    break;

                case 4:
                    reportService.displaySupplierReport();
                    break;

                case 5:
                    reportService.displayTransactionReport();
                    break;

                case 6:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    private static String readText(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }

    private static int readInt(String message) {

        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String message) {

        while (true) {
            System.out.print(message);

            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }
}