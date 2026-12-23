package product;

import java.lang.reflect.Field;

public class BulkProduct extends Product{

    private  int bulkThreshold;
    private double discountPercent;

    public int getBulkThreshold() {
        return bulkThreshold;
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(double discountPercent) {
        if(discountPercent <= 0 || discountPercent > 50){
            throw new IllegalArgumentException("Discount Percent Must be greater than 0 and at most 50");
        }
        this.discountPercent = discountPercent;
    }

    public void setBulkThreshold(int bulkThreshold) {
        if(bulkThreshold < 2){
            throw new IllegalArgumentException("bulk threshold must be at least 2");
        }
        this.bulkThreshold = bulkThreshold;
    }

    public BulkProduct(String id, String name, double basePrice, int bulkThreshold, double discountPercent) {
        super(id, name, basePrice);
        setDiscountPercent(discountPercent);
        setBulkThreshold(bulkThreshold);
    }

    @Override
    public double calculateItemTotal(int quantity) {
        validateQuantity(quantity);
        if(quantity >= bulkThreshold){
            //               10%
            return (100 - discountPercent) * getBasePrice() * quantity /100;
        }
        return getBasePrice() * quantity;
    }

    @Override
    public String getPricingNote() {
        return discountPercent + "% off when buying " + bulkThreshold + " or more";
    }

}
