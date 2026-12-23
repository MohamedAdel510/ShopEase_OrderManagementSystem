package store;

import order.Order;
import product.BulkProduct;
import product.FragileProduct;
import product.Product;
import product.RegularProduct;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Store {
    private final ArrayList<Product> catalog;
    private final ArrayList<Order> orders;

    public Store() {
        catalog = new ArrayList<>();
        catalog.add(new RegularProduct("P1", "Wireless Mouse", 350.0));
        catalog.add(new BulkProduct("P2", "USB-C Cable", 120.0, 5, 10.0d));
        catalog.add(new FragileProduct("P3", "Glass Vase", 480.0, 30.0));
        catalog.add(new BulkProduct("P4", "Notebook A5", 45.0, 10, 15.0));
        catalog.add(new RegularProduct("P5", "Desk Lamp", 900.0));
        catalog.add(new FragileProduct("P6", "Ceramic Mug Set", 260.0, 20.0));
        orders = new ArrayList<>();
    }

    public List<Product> getCatalog() {
        return  List.copyOf(catalog);
    }



    public Product findProduct(String productId) {
        for (Product product : catalog) {
            if (product.getId().equalsIgnoreCase(productId.trim())) {
                return product;
            }
        }
        throw new IllegalArgumentException("Product not found: "+ productId);
    }

    public Order creatOrder(String customerName) {
        Order newOrder = new Order(customerName);
        orders.add(newOrder);
        return newOrder;
    }

    public Order findOrder(String orderId){
        for (Order order : orders){
            if(order.getOrderId().equalsIgnoreCase(orderId.trim())){
                return order;
            }
        }
        throw new IllegalArgumentException("Order not found: " + orderId);
    }

    public List<Order> getAllOrders(){
        return List.copyOf(orders);
    }
}