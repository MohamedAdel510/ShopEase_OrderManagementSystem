package order;

import product.Product;

public class OrderItem {
    private Product product;
    private int quantity;

    public OrderItem(Product product, int quantity) {
        setProduct(product);
        setQuantity(quantity);
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        if(product == null){
            throw new IllegalArgumentException("invalid Product");
        }
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
       if(quantity < 1 || quantity > 50){
           throw new IllegalArgumentException("Must be between 1 and 50");
       }
       this.quantity = quantity;
    }

    public double getTotal(){
        return product.calculateItemTotal(quantity);
    }

    public void increaseQuantity(int extra){
        if(extra < 1){
            throw new IllegalArgumentException("extra quantity must be at least 1");
        }
        if(quantity + extra > 50){
            throw new IllegalArgumentException("Quantity cannot exceed 50 (current: " + quantity + ").");
        }
        this.quantity+= extra;
    }

    @Override
    public String toString() {
    return "Product Name: " + product.getName() + ", Quantity: " + quantity + ", Total: " + getTotal() + "\n";
    }
}
