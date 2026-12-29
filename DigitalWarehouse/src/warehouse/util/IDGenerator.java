package warehouse.util;

import java.util.ArrayList;

public class IDGenerator {

    private static int userCounter = 1000;
    private static int productCounter = 2000;
    private static int supplierCounter = 3000;
    private static int orderCounter = 4000;
    private static int transactionCounter = 5000;

    public static void initializeCounters() {

        userCounter = getMaximumId("users.txt", 0, 1000);
        productCounter = getMaximumId("products.txt", 0, 2000);
        supplierCounter = getMaximumId("suppliers.txt", 0, 3000);
        orderCounter = getMaximumId("orders.txt", 0, 4000);
        transactionCounter = getMaximumId("transactions.txt", 0, 5000);
    }

    private static int getMaximumId(String fileName,
                                    int column,
                                    int defaultValue) {

        int maximum = defaultValue;

        ArrayList<String> records = FileHandler.readData(fileName);

        for (String record : records) {

            try {
                String[] parts = record.split("\\|", -1);
                int id = Integer.parseInt(parts[column]);

                if (id > maximum) {
                    maximum = id;
                }

            } catch (Exception e) {
            	
            }
        }

        return maximum;
    }

    public static int generateUserID() {
        return ++userCounter;
    }

    public static int generateProductID() {
        return ++productCounter;
    }

    public static int generateSupplierID() {
        return ++supplierCounter;
    }

    public static int generateOrderID() {
        return ++orderCounter;
    }

    public static int generateTransactionID() {
        return ++transactionCounter;
    }
}