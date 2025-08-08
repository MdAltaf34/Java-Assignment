class Invoice {
    private String partNumber;
    private String partDescription;
    private int quantityOfPurchased;
    private double pricePerItem;

    public Invoice(String partNumber, String partDescription, int quantityOfPurchased, double pricePerItem) {
        this.partNumber = partNumber;
        this.partDescription = partDescription;
        this.quantityOfPurchased = quantityOfPurchased;
        this.pricePerItem = pricePerItem;
    }

    public void setPartNumber(String partNumber) {
        this.partNumber = partNumber;
    }

    public String getPartNumber() {
        return partNumber;
    }

    public void setPartDescription(String partDescription) {
        this.partDescription = partDescription;
    }

    public String getPartDescription() {
        return partDescription;
    }

    public void setQuantityOfPurchased(int quantityOfPurchased) {
        if (quantityOfPurchased > 0) {
            this.quantityOfPurchased = quantityOfPurchased;
        } else {
            this.quantityOfPurchased = 0;
        }
    }

    public int getQuantityOfPurchased() {
        return quantityOfPurchased;
    }

    public void setPricePerItem(double pricePerItem) {
        if (pricePerItem > 0) {
            this.pricePerItem = pricePerItem;
        } else {
            this.pricePerItem = 0;
        }
    }

    public double getPricePerItem() {
        return pricePerItem;
    }

    public double getInvoiceAmount() {
        return pricePerItem * quantityOfPurchased;
    }
}

public class InvoiceTest {
    public static void main(String[] args) {
        Invoice one = new Invoice("5M", "Toy", 10, 1.5);
        System.out.println("Part number: " + one.getPartNumber() + "; Part description: " +
                one.getPartDescription() +
                "; Sold: " + one.getQuantityOfPurchased() + "; Price: " + one.getPricePerItem() + "; Invoice amount: " +
                one.getInvoiceAmount());
        one.setPartNumber("100M");
        one.setPartDescription("IBM");
        one.setQuantityOfPurchased(1000);
        one.setPricePerItem(1500.99);
        System.out.println("After changing:");
        System.out.println("Part number: " + one.getPartNumber() + "; Part description: " +
                one.getPartDescription() +
                "; Sold: " + one.getQuantityOfPurchased() + "; Price: " + one.getPricePerItem() + "; Invoice amount: " +
                one.getInvoiceAmount());
    }
}