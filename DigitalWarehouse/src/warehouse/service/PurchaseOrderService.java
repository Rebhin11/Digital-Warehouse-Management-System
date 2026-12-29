package warehouse.service;

import java.time.LocalDate;
import java.util.ArrayList;

import warehouse.model.PurchaseOrder;
import warehouse.model.Product;
import warehouse.model.Supplier;
import warehouse.util.FileHandler;
import warehouse.util.IDGenerator;

public class PurchaseOrderService {

    private ArrayList<PurchaseOrder> orders;
    private InventoryService inventoryService;
    private SupplierService supplierService;
    private StockService stockService;

    public PurchaseOrderService(InventoryService inventoryService,
                                SupplierService supplierService,
                                StockService stockService) {

        this.inventoryService = inventoryService;
        this.supplierService = supplierService;
        this.stockService = stockService;

        orders = new ArrayList<>();
        loadOrders();
    }

    private void loadOrders() {

        ArrayList<String> data = FileHandler.readData("orders.txt");

        for (String line : data) {

            try {
                String[] parts = line.split("\\|", -1);

                if (parts.length != 7) {
                    continue;
                }

                PurchaseOrder order = new PurchaseOrder(
                    Integer.parseInt(parts[0]),
                    Integer.parseInt(parts[1]),
                    Integer.parseInt(parts[2]),
                    Integer.parseInt(parts[3]),
                    Double.parseDouble(parts[4]),
                    parts[5],
                    parts[6]
                );

                orders.add(order);

            } catch (Exception e) {
                System.out.println("Invalid order record skipped.");
            }
        }
    }

    public void createOrder(int supplierId,
                            int productId,
                            int quantity,
                            double totalAmount) {

        if (supplierId <= 0 || productId <= 0 ||
            quantity <= 0 || totalAmount <= 0) {

            System.out.println("Invalid order details.");
            return;
        }

        Supplier supplier =
                supplierService.searchSupplierById(supplierId);

        Product product =
                inventoryService.searchById(productId);

        if (supplier == null) {
            System.out.println("Supplier not found.");
            return;
        }

        if (product == null) {
            System.out.println("Product not found.");
            return;
        }

        int orderId = IDGenerator.generateOrderID();
        String date = LocalDate.now().toString();

        PurchaseOrder order = new PurchaseOrder(
            orderId,
            supplierId,
            productId,
            quantity,
            totalAmount,
            date,
            "PENDING"
        );

        orders.add(order);
        saveOrders();

        System.out.println("\nPurchase order created successfully!");
        System.out.println("Order ID: " + orderId);
        System.out.println("Status  : PENDING");
    }

    public void displayAllOrders() {

        if (orders.isEmpty()) {
            System.out.println("No purchase orders found.");
            return;
        }

        for (PurchaseOrder order : orders) {
            order.displayOrder();
        }
    }

    public PurchaseOrder searchOrderById(int orderId) {

        for (PurchaseOrder order : orders) {

            if (order.getOrderId() == orderId) {
                return order;
            }
        }

        return null;
    }

    public void updateOrderStatus(int orderId, String status) {

        if (!status.equalsIgnoreCase("APPROVED") &&
            !status.equalsIgnoreCase("REJECTED")) {

            System.out.println("Only APPROVED or REJECTED is allowed here.");
            return;
        }

        PurchaseOrder order = searchOrderById(orderId);

        if (order == null) {
            System.out.println("Order not found.");
            return;
        }

        if (!order.getStatus().equalsIgnoreCase("PENDING")) {
            System.out.println("Only pending orders can be updated.");
            return;
        }

        order.setStatus(status.toUpperCase());
        saveOrders();

        System.out.println("Order status updated to " + status.toUpperCase());
    }

    public void receiveOrder(int orderId, String performedBy) {

        PurchaseOrder order = searchOrderById(orderId);

        if (order == null) {
            System.out.println("Order not found.");
            return;
        }

        if (!order.getStatus().equalsIgnoreCase("APPROVED")) {
            System.out.println("Only approved orders can be received.");
            return;
        }

        Product product =
                inventoryService.searchById(order.getProductId());

        if (product == null) {
            System.out.println("Product no longer exists.");
            return;
        }

        boolean success = stockService.stockIn(
            order.getProductId(),
            order.getQuantity(),
            performedBy,
            "Purchase Order Received - ID " + orderId
        );

        if (success) {

            order.setStatus("RECEIVED");
            saveOrders();

            System.out.println("Purchase order received successfully!");
            System.out.println("Inventory stock has been updated.");
        }
    }

    private void saveOrders() {

        ArrayList<String> data = new ArrayList<>();

        for (PurchaseOrder order : orders) {

            data.add(
                order.getOrderId() + "|" +
                order.getSupplierId() + "|" +
                order.getProductId() + "|" +
                order.getQuantity() + "|" +
                order.getTotalAmount() + "|" +
                order.getOrderDate() + "|" +
                order.getStatus()
            );
        }

        FileHandler.overwriteData("orders.txt", data);
    }
}