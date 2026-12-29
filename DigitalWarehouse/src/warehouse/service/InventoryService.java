package warehouse.service;

import java.util.ArrayList;

import warehouse.model.Product;
import warehouse.util.FileHandler;
import warehouse.util.IDGenerator;
import warehouse.util.Validator;

public class InventoryService {

    private ArrayList<Product> products;

    public InventoryService() {
        products = new ArrayList<>();
        loadProducts();
    }

    private void loadProducts() {

        ArrayList<String> records =
                FileHandler.readData("products.txt");

        for (String record : records) {

            try {
                String[] data = record.split("\\", -1);

                if (data.length == 8) {

                    Product product = new Product(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        Double.parseDouble(data[3]),
                        Integer.parseInt(data[4]),
                        Integer.parseInt(data[5]),
                        data[6],
                        data[7]
                    );

                    products.add(product);
                }

            } catch (Exception e) {
                System.out.println("Invalid product record found.");
            }
        }
    }

    private void saveProducts() {

        ArrayList<String> records = new ArrayList<>();

        for (Product product : products) {

            String record =
                    product.getProductId() + "|" +
                    product.getProductName() + "|" +
                    product.getCategory() + "|" +
                    product.getPrice() + "|" +
                    product.getQuantity() + "|" +
                    product.getMinimumStock() + "|" +
                    product.getLocation() + "|" +
                    product.getExpiryDate();

            records.add(record);
        }

        FileHandler.overwriteData("products.txt", records);
    }

    public boolean addProduct(String name, String category,
                              double price, int quantity,
                              int minimumStock, String location,
                              String expiryDate) {

        if (!Validator.isNotEmpty(name)
                || !Validator.isNotEmpty(category)
                || price < 0
                || quantity < 0
                || minimumStock < 0
                || !Validator.isNotEmpty(location)
                || !Validator.isNotEmpty(expiryDate)
                || containsSeparator(name, category, location, expiryDate)) {

            return false;
        }

        int productId = IDGenerator.generateProductID();

        Product product = new Product(
            productId,
            name,
            category,
            price,
            quantity,
            minimumStock,
            location,
            expiryDate
        );

        products.add(product);
        saveProducts();

        System.out.println("Product added successfully!");
        System.out.println("Product ID: " + productId);

        return true;
    }

    public void displayAllProducts() {

        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        for (Product product : products) {
            product.displayProduct();
        }
    }

    public Product searchById(int productId) {

        for (Product product : products) {

            if (product.getProductId() == productId) {
                return product;
            }
        }

        return null;
    }

    public void searchByName(String name) {

        boolean found = false;

        for (Product product : products) {

            if (product.getProductName()
                    .equalsIgnoreCase(name)) {

                product.displayProduct();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Product not found.");
        }
    }

    public boolean updateProduct(int productId,
                                 String name,
                                 String category,
                                 double price,
                                 int minimumStock,
                                 String location,
                                 String expiryDate) {

        Product product = searchById(productId);

        if (product == null) {
            System.out.println("Product not found.");
            return false;
        }

        if (!Validator.isNotEmpty(name)
                || !Validator.isNotEmpty(category)
                || price < 0
                || minimumStock < 0
                || !Validator.isNotEmpty(location)
                || !Validator.isNotEmpty(expiryDate)
                || containsSeparator(name, category, location, expiryDate)) {

            System.out.println("Invalid product details.");
            return false;
        }

        product.setProductName(name);
        product.setCategory(category);
        product.setPrice(price);
        product.setMinimumStock(minimumStock);
        product.setLocation(location);
        product.setExpiryDate(expiryDate);

        saveProducts();

        System.out.println("Product updated successfully!");
        return true;
    }

    public boolean deleteProduct(int productId) {

        Product product = searchById(productId);

        if (product == null) {
            System.out.println("Product not found.");
            return false;
        }

        products.remove(product);
        saveProducts();

        System.out.println("Product deleted successfully!");
        return true;
    }

    public void displayLowStockProducts() {

        boolean found = false;

        for (Product product : products) {

            if (product.getQuantity()
                    <= product.getMinimumStock()) {

                product.displayProduct();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No low-stock products.");
        }
    }
    
    public boolean updateStockQuantity(int productId, int newQuantity) {

        Product product = searchById(productId);

        if (product == null || newQuantity < 0) {
            return false;
        }

        product.setQuantity(newQuantity);
        saveProducts();

        return true;
    }

    private boolean containsSeparator(String... values) {

        for (String value : values) {

            if (value.contains("|")
                    || value.contains("\n")
                    || value.contains("\r")) {
                return true;
            }
        }

        return false;
    }
    
    public ArrayList<Product> getAllProducts(){
    	return new ArrayList<>(products);
    }
}