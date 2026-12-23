package order;

import payment.PaymentMethod;
import product.Product;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Order {
     final String orderId;
     static int  nextOrderNumber = 1000;
     String customerName;
     final ArrayList<OrderItem> items;
     OrderStatus orderStatus;
     String paymentMethodName;
     double paymentFee;
     double amountPaid;

    public Order(String customerName, ArrayList<OrderItem> items, OrderStatus orderStatus, String paymentMethodName, double paymentFee, double amountPaid) {
        setCustomerName(customerName);
        this.orderId = "ORD-" + ++nextOrderNumber;
        this.items = items;
        this.orderStatus = orderStatus;
        this.paymentMethodName = paymentMethodName;
        this.paymentFee = paymentFee;
        this.amountPaid = amountPaid;
    }

    public Order(String customerName){
        this(customerName, new ArrayList<>(), OrderStatus.PENDING, "", 0, 0);
    }

    public String getOrderId() {
        return orderId;
    }

    public static int getNextOrderNumber() {
        return nextOrderNumber;
    }


    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        if(customerName == null || !customerName.matches("[\\p{L} ]{3,}") ){
            throw new IllegalArgumentException("Customer name required must contain at least 3 letters.");
        }
        this.customerName = customerName;
    }

    public ArrayList<OrderItem> getItems() {
        return (ArrayList<OrderItem>) List.copyOf(items);
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public String getPaymentMethodName() {
        return paymentMethodName;
    }

    public double getPaymentFee() {
        return paymentFee;
    }
    public double getAmountPaid() {
        return amountPaid;
    }
    public OrderItem findOrderItem(String productId){
        for(OrderItem item : items){
            if (item.getProduct().getId().equalsIgnoreCase(productId)){
               return item;
            }
        }
        return null;
    }

    public OrderItem addItem(Product product, int quantity){
        if(orderStatus != OrderStatus.PENDING){
            throw new IllegalStateException("Items can only be changed while the order is PENDING. Current status: "  + orderStatus);
        }
        if(product == null || (quantity < 1 || quantity > 50)){
            throw new IllegalArgumentException("invalid product, quantity must between 1 and 50");
        }
        OrderItem existingOrderItem = findOrderItem(product.getId());
        if(existingOrderItem != null){
            existingOrderItem.increaseQuantity(quantity);
            return existingOrderItem;
        }
        OrderItem newOrderItem = new OrderItem(product, quantity);
        items.add(newOrderItem);
        return newOrderItem;
    }

    public void removeItem(String productId){
        if(orderStatus != OrderStatus.PENDING) {
            throw new IllegalStateException("Order can not be removed order status: " + orderStatus);
        }
        OrderItem foundedOrderItem = findOrderItem(productId);
        if(foundedOrderItem == null){
            throw new IllegalArgumentException("Product " + productId + " is not in order " + this.getOrderId());
        }
        items.remove(foundedOrderItem);
    }

    public double calculateTotal(){
        double total = 0.0d;
        for(OrderItem item : items){
            total += item.getTotal();
        }
        return total;
    }

     void changeStatus(OrderStatus next){
        if(!orderStatus.canMoveTo(next)){
            throw new IllegalStateException(
                    "Cannot move order " + orderId + " from " + orderStatus + " to " + next + ".");
        }
        orderStatus = next;
    }

    public boolean pay(PaymentMethod method){
        if(method == null){
            throw new IllegalArgumentException("Method is required");
        }
        if(!orderStatus.canMoveTo(OrderStatus.PAID)){
            throw new IllegalStateException(
                    "Cannot move order " + orderId + " from " + orderStatus + " to "
                            + OrderStatus.PAID + ".");
        }
        if(items.isEmpty()){
            throw new IllegalStateException("Cannot pay for an empty order");
        }
        double total = calculateTotal();
        double fee = method.calculateFee(total);
        double amountToCharge = total + fee;
        if(method.pay(amountToCharge)){
            paymentMethodName = method.getName();
            paymentFee = fee;
            amountPaid = amountToCharge;
            changeStatus(OrderStatus.PAID);
            return true;
        }
        return false;
    }

    public void ship(){
        changeStatus(OrderStatus.SHIPPED);
    }
    public void deliver(){
       changeStatus(OrderStatus.DELIVERED);
    }

    public double cancel(){
        OrderStatus previous = orderStatus;
        changeStatus(OrderStatus.CANCELLED);
        if(previous == OrderStatus.PAID){
            return calculateTotal();
        }
        return 0.0;
    }

    public void showOrderPaymentInfo(){
        System.out.println("Payment Method: " + paymentMethodName);
        System.out.println("Total: " + calculateTotal());
        System.out.println("Fee: " + paymentFee);
        System.out.println("Amount charged: " + amountPaid);
        System.out.println("Status: " + orderStatus);
    }

    @Override
    public String toString() {

        StringBuilder itemsLines = new StringBuilder();
        for(OrderItem item : items){
            itemsLines.append(item.toString());
        }

        String paymentDetails = "";
        if(!paymentMethodName.isEmpty()){
            paymentDetails = "Payment Method Name: " + paymentMethodName + "\n" +
                    "Payment Fee: " + paymentFee + "\n"+
                    "Paid Amount: " + amountPaid+ "\n";
        }

        return "Order Id : " + orderId + "\n" +
            "Customer Name : " + customerName + "\n" +
            "Status : " + orderStatus + " " + orderStatus.getLabel() + "\n" +
            itemsLines +
            "Order total: " + calculateTotal() + "\n" +
            paymentDetails;
    }
}
