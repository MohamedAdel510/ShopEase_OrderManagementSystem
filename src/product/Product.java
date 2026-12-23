package product;

public abstract class Product {
    private final String id;
    private String name;
    private double basePrice;

    public Product(String id, String name, double basePrice){
        if(id == null || id.isBlank())
            throw new IllegalArgumentException("Product ID cannot be empty.");
        this.id = id;
        setName(name);
        setBasePrice(basePrice);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name == null || name.isBlank() ){
            throw new IllegalArgumentException("Name must not be null or blank");
        }
        this.name = name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        if(basePrice <= 0){
            throw  new IllegalArgumentException("Base price must be grater than zero");
        }
        this.basePrice = basePrice;
    }

    public abstract double calculateItemTotal(int quantity);
    public abstract String getPricingNote();
    protected void validateQuantity(int quantity){
        if(quantity < 1){
            throw new IllegalArgumentException("Quantity must be at least 1.");
        }
    }

    @Override
    public String toString() {
        return "ID: " + id +" \n" +
                "Name: " + name + "\n" +
                "Base Price: " + basePrice + "\n"+
                getPricingNote() + "\n";
    }
}
