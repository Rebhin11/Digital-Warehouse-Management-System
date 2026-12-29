package warehouse.service;

import java.time.LocalDate;
import java.util.ArrayList;

import warehouse.model.Product;
import warehouse.model.StockTransaction;
import warehouse.util.FileHandler;
import warehouse.util.IDGenerator;
import warehouse.util.Validator;

public class StockService {

    private InventoryService inventoryService;
    private ArrayList<StockTransaction> transactions;

    public StockService(InventoryService inventoryService) {

        this.inventoryService = inventoryService;
        transactions = new ArrayList<>();

        loadTransactions();
    }

    // Load transaction history
    private void loadTransactions() {

        ArrayList<String> records =
                FileHandler.readData("transactions.txt");

        for (String record : records) {

            try {
                String[] data = record.split("\\|", -1);

                if (data.length == 7) {

                    StockTransaction transaction =
                            new StockTransaction(
                                Integer.parseInt(data[0]),
                                Integer.parseInt(data[1]),
                                data[2],
                                Integer.parseInt(data[3]),
                                data[4],
                                data[5],
                                data[6]
                            );

                    transactions.add(transaction);
                }

            } catch (Exception e) {
                System.out.println("Invalid transaction record found.");
            }
        }
    }

    // Stock IN
    public boolean stockIn(int productId, int quantity,
                           String performedBy, String remarks) {

        if (quantity <= 0 || !Validator.isNotEmpty(performedBy)
                || !Validator.isNotEmpty(remarks)) {

            System.out.println("Invalid stock details.");
            return false;
        }

        if (containsSeparator(performedBy, remarks)) {
            System.out.println("Invalid characters in input.");
            return false;
        }

        Product product = inventoryService.searchById(productId);

        if (product == null) {
            System.out.println("Product not found.");
            return false;
        }

        long newQuantity = (long) product.getQuantity() + quantity;

        if (newQuantity > Integer.MAX_VALUE) {
            System.out.println("Stock quantity limit exceeded.");
            return false;
        }

        boolean updated = inventoryService.updateStockQuantity(
            productId, (int) newQuantity
        );

        if (!updated) {
            return false;
        }

        addTransaction(
            productId, "STOCK_IN", quantity, performedBy, remarks
        );

        System.out.println("Stock added successfully!");
        System.out.println("Available Stock: " + newQuantity);

        return true;
    }

    // Stock OUT
    public boolean stockOut(int productId, int quantity,
                            String performedBy, String remarks) {

        if (quantity <= 0 || !Validator.isNotEmpty(performedBy)
                || !Validator.isNotEmpty(remarks)) {

            System.out.println("Invalid stock details.");
            return false;
        }

        if (containsSeparator(performedBy, remarks)) {
            System.out.println("Invalid characters in input.");
            return false;
        }

        Product product = inventoryService.searchById(productId);

        if (product == null) {
            System.out.println("Product not found.");
            return false;
        }

        if (product.getQuantity() < quantity) {
            System.out.println("Insufficient stock!");
            return false;
        }

        int newQuantity = product.getQuantity() - quantity;

        boolean updated = inventoryService.updateStockQuantity(
            productId, newQuantity
        );

        if (!updated) {
            return false;
        }

        addTransaction(
            productId, "STOCK_OUT", quantity, performedBy, remarks
        );

        System.out.println("Stock dispatched successfully!");
        System.out.println("Available Stock: " + newQuantity);

        return true;
    }

    // Add transaction record
    private void addTransaction(int productId, String type,
                                int quantity, String performedBy,
                                String remarks) {

        int transactionId = IDGenerator.generateTransactionID();

        String date = LocalDate.now().toString();

        StockTransaction transaction = new StockTransaction(
            transactionId,
            productId,
            type,
            quantity,
            date,
            performedBy,
            remarks
        );

        transactions.add(transaction);

        String record =
                transactionId + "|" +
                productId + "|" +
                type + "|" +
                quantity + "|" +
                date + "|" +
                performedBy + "|" +
                remarks;

        FileHandler.writeData("transactions.txt", record);
    }

    // Display transaction history
    public void displayTransactions() {

        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        for (StockTransaction transaction : transactions) {
            transaction.displayTransaction();
        }
    }

    // Prevent file format issues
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
}