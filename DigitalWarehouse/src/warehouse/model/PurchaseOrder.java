package warehouse.model;

public class PurchaseOrder {

    private int orderId;
    private int supplierId;
    private int productId;
    private int quantity;
    private double totalAmount;
    private String orderDate;
    private String status;

    public PurchaseOrder(int orderId, int supplierId,
                         int productId, int quantity,
                         double totalAmount, String orderDate,
                         String status) {

        this.orderId = orderId;
        this.supplierId = supplierId;
        this.productId = productId;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
        this.orderDate = orderDate;
        this.status = status;
    }

    public int getOrderId() {
        return orderId;
    }

    public int getSupplierId() {
        return supplierId;
    }

    public int getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getOrderDate() {
        return orderDate;
    }

    public String getStatus() {
        return status;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displayOrder() {

        System.out.println("----------------------------------");
        System.out.println("Order ID       : " + orderId);
        System.out.println("Supplier ID    : " + supplierId);
        System.out.println("Product ID     : " + productId);
        System.out.println("Quantity       : " + quantity);
        System.out.println("Total Amount   : " + totalAmount);
        System.out.println("Order Date     : " + orderDate);
        System.out.println("Order Status   : " + status);
        System.out.println("----------------------------------");
    }
}