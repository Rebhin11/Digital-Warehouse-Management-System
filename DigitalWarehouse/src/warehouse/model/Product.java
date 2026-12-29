package warehouse.model;

public class Product {

    private int productId;
    private String productName;
    private String category;
    private double price;
    private int quantity;
    private int minimumStock;
    private String location;
    private String expiryDate;

    public Product(int productId, String productName, String category,
                   double price, int quantity, int minimumStock,
                   String location, String expiryDate) {

        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.minimumStock = minimumStock;
        this.location = location;
        this.expiryDate = expiryDate;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getMinimumStock() {
        return minimumStock;
    }

    public String getLocation() {
        return location;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setMinimumStock(int minimumStock) {
        this.minimumStock = minimumStock;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public void displayProduct() {
        System.out.println("----------------------------------");
        System.out.println("Product ID     : " + productId);
        System.out.println("Product Name   : " + productName);
        System.out.println("Category       : " + category);
        System.out.println("Price          : " + price);
        System.out.println("Quantity       : " + quantity);
        System.out.println("Minimum Stock  : " + minimumStock);
        System.out.println("Location       : " + location);
        System.out.println("Expiry Date    : " + expiryDate);
        System.out.println("----------------------------------");
    }
}