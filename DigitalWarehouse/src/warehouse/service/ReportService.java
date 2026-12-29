package warehouse.service;

import java.util.ArrayList;

import warehouse.model.Product;
import warehouse.util.FileHandler;

public class ReportService {

    private InventoryService inventoryService;
    private SupplierService supplierService;

    public ReportService(InventoryService inventoryService,
                         SupplierService supplierService) {

        this.inventoryService = inventoryService;
        this.supplierService = supplierService;
    }

    public void displayStockSummary() {

        ArrayList<Product> products =
                getAllProducts();

        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        int totalProducts = products.size();
        long totalQuantity = 0;
        int lowStockCount = 0;
        int outOfStockCount = 0;

        for (Product product : products) {

            totalQuantity += product.getQuantity();

            if (product.getQuantity() == 0) {
                outOfStockCount++;
            }

            if (product.getQuantity()
                    <= product.getMinimumStock()) {
                lowStockCount++;
            }
        }

        System.out.println("\n========== STOCK SUMMARY ==========");
        System.out.println("Total Products : " + totalProducts);
        System.out.println("Total Units    : " + totalQuantity);
        System.out.println("Low Stock Items: " + lowStockCount);
        System.out.println("Out of Stock   : " + outOfStockCount);
        System.out.println("===================================");
    }

    public void displayInventoryValuation() {

        ArrayList<Product> products =
                getAllProducts();

        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        double totalValue = 0;

        System.out.println("\n====== INVENTORY VALUATION ======");

        for (Product product : products) {

            double value =
                    product.getPrice() * product.getQuantity();

            totalValue += value;

            System.out.println(
                product.getProductName() +
                " | Quantity: " + product.getQuantity() +
                " | Value: Rs. " + value
            );
        }

        System.out.println("---------------------------------");
        System.out.println("Total Inventory Value: Rs. " + totalValue);
        System.out.println("=================================");
    }

    public void displayLowStockReport() {

        System.out.println("\n======= LOW STOCK REPORT =======");

        ArrayList<Product> products =
                getAllProducts();

        boolean found = false;

        for (Product product : products) {

            if (product.getQuantity()
                    <= product.getMinimumStock()) {

                System.out.println(
                    "ID: " + product.getProductId() +
                    " | Name: " + product.getProductName() +
                    " | Available: " + product.getQuantity() +
                    " | Minimum: " + product.getMinimumStock()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No low stock products.");
        }

        System.out.println("================================");
    }

    public void displaySupplierReport() {

        ArrayList<String> records =
                FileHandler.readData("suppliers.txt");

        System.out.println("\n======= SUPPLIER REPORT =======");

        if (records.isEmpty()) {
            System.out.println("No suppliers available.");
            return;
        }

        supplierService.displayAllSuppliers();

        System.out.println("Total Suppliers: " + records.size());
        System.out.println("================================");
    }

    public void displayTransactionReport() {

        ArrayList<String> records =
                FileHandler.readData("transactions.txt");

        System.out.println("\n====== TRANSACTION REPORT ======");

        if (records.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        for (String record : records) {

            String[] data = record.split("\\|", -1);

            if (data.length == 7) {

                System.out.println(
                    "Transaction ID: " + data[0] +
                    " | Product ID: " + data[1] +
                    " | Type: " + data[2] +
                    " | Quantity: " + data[3] +
                    " | Date: " + data[4] +
                    " | User: " + data[5] +
                    " | Remarks: " + data[6]
                );
            }
        }

        System.out.println("================================");
    }

    private ArrayList<Product> getAllProducts() {

        ArrayList<Product> productList =
                new ArrayList<>();

        productList = inventoryService.getAllProducts();

        return productList;
    }
}