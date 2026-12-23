package product;

public class FragileProduct extends Product{
    private double packagingFee;

    public double getPackagingFee() {
        return packagingFee;
    }

    public void setPackagingFee(double packagingFee) {
        if(packagingFee < 0){
            throw new IllegalArgumentException("Packaging fee must be greater than 0");
        }
        this.packagingFee = packagingFee;
    }

    public FragileProduct(String id, String name, double basePrice, double packagingFee) {
        super(id, name, basePrice);
        setPackagingFee(packagingFee);
    }

    @Override
    public double calculateItemTotal(int quantity) {
        validateQuantity(quantity);
        return (getBasePrice() + getPackagingFee())*quantity;
    }

    @Override
    public String getPricingNote() {
        return "+" + packagingFee + " packaging fee per unit";
    }

}
