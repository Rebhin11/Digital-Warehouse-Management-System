package warehouse.model;

public class StockTransaction {

    private int transactionId;
    private int productId;
    private String transactionType;
    private int quantity;
    private String transactionDate;
    private String performedBy;
    private String remarks;

    public StockTransaction(int transactionId, int productId,
                            String transactionType, int quantity,
                            String transactionDate, String performedBy,
                            String remarks) {

        this.transactionId = transactionId;
        this.productId = productId;
        this.transactionType = transactionType;
        this.quantity = quantity;
        this.transactionDate = transactionDate;
        this.performedBy = performedBy;
        this.remarks = remarks;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public int getProductId() {
        return productId;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getTransactionDate() {
        return transactionDate;
    }

    public String getPerformedBy() {
        return performedBy;
    }

    public String getRemarks() {
        return remarks;
    }

    public void displayTransaction() {

        System.out.println("----------------------------------");
        System.out.println("Transaction ID   : " + transactionId);
        System.out.println("Product ID       : " + productId);
        System.out.println("Transaction Type : " + transactionType);
        System.out.println("Quantity         : " + quantity);
        System.out.println("Date             : " + transactionDate);
        System.out.println("Performed By     : " + performedBy);
        System.out.println("Remarks          : " + remarks);
        System.out.println("----------------------------------");
    }
}