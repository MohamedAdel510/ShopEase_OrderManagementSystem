package app;

import order.Order;
import order.OrderItem;
import payment.CardPayment;
import payment.CashOnDelivery;
import payment.PaymentMethod;
import payment.paymentFactory.PaymentFactory;
import product.Product;
import store.Store;
import tools.Validations;

import java.util.List;
import java.util.Scanner;

public class App {

    private final static String[] menuOptions = new String[]{
            "View products",
            "Create new order",
            "Add product to order",
            "Remove product from order",
            "View order details",
            "Pay for order",
            "Ship order",
            "Mark order as delivered",
            "Cancel order",
            "View all orders",
    };
    private final static String[] subMenu = new String[]{"Back"};
    private static final Store store = new Store();
    private static final String[] payOptions = new String[]{"Cash on Delivery", "Card", "Wallet"};
    private static void printOptions(String []options, String endOption){
        for(int i = 0; i < options.length; i++){
            System.out.println(i+1+". " + options[i]);
        }
        System.out.println("0. " + endOption);
    }
    private static void viewProductsOption(){
        List<Product> products = store.getCatalog();
        System.out.println("----All Catalog---");
        for (Product product : products){
            System.out.println(product.toString());
            System.out.println("----------------");
        }
    }
    private static Scanner scanner = new Scanner(System.in);
    private static void createNewOrderOption(){
        String customerName = Validations.getValidName("Enter Customer Name: ");
        Order newOrder = store.creatOrder(customerName);
        System.out.println("Order " + newOrder.getOrderId() + " created for " + newOrder.getCustomerName() + " Status: " + newOrder.getOrderStatus());
    }
    private static void AddProductToOrderOption(){
        String orderId = Validations.getValidString("Enter Order Id: ");
        Order order;
        try{
            order = store.findOrder(orderId);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return;
        }
        String  productId = Validations.getValidString("Enter Product Id: ");
        Product product;
        try{
            product = store.findProduct(productId);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return;
        }
        int quantity = Validations.getPositiveInt("Enter Quantity: ");

        try{
            OrderItem item = order.addItem(product, quantity);

            System.out.println("Added " + quantity +" X "+ product.getName() + " to " + order.getOrderId()
                    + " Now: quantity " + item.getQuantity() + "\n" + "Total : " + order.calculateTotal());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    private static void removeProductFromOrderOption(){
        String orderId = Validations.getValidString("Enter Order Id: ");
        Order order;
        try{
            order = store.findOrder(orderId);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return;
        }
        String productId = Validations.getValidString("Enter Product Id: ");
        try{
            order.removeItem(productId);
            System.out.println("Removed "+ productId + " from " + orderId +". New Total: " + order.calculateTotal());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    private static void viewOrderDetailsOption(){
        String orderId = Validations.getValidString("Enter Order Id: ");
        Order order;
        try{
            order = store.findOrder(orderId);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return;
        }
        System.out.println("------ Order Details -----");
        System.out.println(order.toString());
    }
    private static PaymentMethod readPaymentMethod(){
        printOptions(payOptions, "Cancel");
        return switch (Validations.getValidOption(0, payOptions.length)){
            case 0 -> null;
            case 1 -> PaymentFactory.createCashOnDelivery();
            case 2 -> {
                String cardHolderName = Validations.getValidString("Enter Card Holder Name: ");
                String cardHolderNumber = Validations.getValidStringBasedOnRegex("Enter Card Holder Number: ","\\d{16}", "Card number must be 16 digits");
                double availableLimit = Validations.getPositiveDouble("Enter Available limit for this card: ");
                yield PaymentFactory.createCard(cardHolderName, cardHolderNumber, availableLimit);
            }
            default -> {
                String phoneNumber = Validations.getValidStringBasedOnRegex("Enter Phone Number: ", "01\\d{9}", "Exactly 11 digits, starting with “01”");
                double balance = Validations.getPositiveDouble("Enter Wallet Balance: ");
                yield  PaymentFactory.createWallet(phoneNumber, balance);
            }
        };
    }
    private static void showOrderPaymentInfo(Order order){
        System.out.println("Payment Method: " + order.getPaymentMethodName());
        System.out.println("Total: " + order.calculateTotal());
        System.out.println("Fee: " + order.getPaymentFee());
        System.out.println("Amount charged: " + order.getAmountPaid());
        System.out.println("Status: " + order.getOrderStatus());
    }
    private static void payForOrderOption(){
        String orderId = Validations.getValidString("Enter Order Id: ");
        Order order;
        try{
            order = store.findOrder(orderId);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return;
        }
        System.out.println(order.toString());

        PaymentMethod paymentMethod;
        try{
             paymentMethod = readPaymentMethod();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return;
        }
        if(paymentMethod == null){
            System.out.println("Payment Canceled");
            return;
        }
        boolean success;
        try{
            success = order.pay(paymentMethod); // try catch
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return;
        }
        if(success){
           showOrderPaymentInfo(order);
           return;
        }
        System.out.println("Payment declined by <"+paymentMethod.getName() +">. Order <"+order.getOrderId()+"> is still "+order.getOrderStatus()+".");
    }
    private static void shipOrderOption(){
        String orderId = Validations.getValidString("Enter Order Id: ");
        Order order;
        try{
            order = store.findOrder(orderId);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return;
        }
        try{
            order.ship();
            System.out.println("Order "+order.getOrderId()+" is now SHIPPED.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    private static void markOrderAsDeliveredOption(){
        String orderId = Validations.getValidString("Enter Order Id: ");
        Order order;
        try{
            order = store.findOrder(orderId);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return;
        }
        try{
            order.deliver();
            System.out.println("Order "+order.getOrderId()+" is now DELIVERED.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void viewAllOrdersOption(){
        System.out.println("------- All Orders ------");
        for (Order order : store.getAllOrders()){
            System.out.println(order.toString());
        }
        System.out.println("-------------------------");
    }

    private static void cancelOrderOption(){
        String orderId = Validations.getValidString("Enter Order Id: ");
        Order order;
        try{
            order = store.findOrder(orderId);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return;
        }
        double refund;
        try{
             refund = order.cancel();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return;
        }
        if (refund > 0) {
            System.out.println("Order " + order.getOrderId() + " is now CANCELLED.");
            System.out.printf("Refund: %.2f (the payment fee of %.2f is not refunded)%n",
                    refund, order.getPaymentFee());
        } else {
            System.out.println("Order " + order.getOrderId() + " is now CANCELLED.");
            System.out.println("No refund needed.");
        }
    }
    public static void run(){
        while(true){
            System.out.println("===== ShopEase Order Manager =====");
            printOptions(menuOptions, "Exit");
            switch (Validations.getValidOption(0, menuOptions.length)){
                case 1: // View products
                    viewProductsOption();
                    break;
                case 2: // create new order
                    createNewOrderOption();
                    break; //
                case 3:  // Add product to order
                    AddProductToOrderOption();
                    break;
                case 4: // Remove product from order
                    removeProductFromOrderOption();
                    break;
                case 5:
                    viewOrderDetailsOption();
                    break;
                case 6:
                    payForOrderOption();
                    break;
                case 7:
                    shipOrderOption();
                    break;
                case 8:
                    markOrderAsDeliveredOption();
                    break;
                case 9:
                    cancelOrderOption();
                    break;
                case 10:
                    viewAllOrdersOption();
                    break;
                case 0:
                    return;
            }
            System.out.println("================================");
            printOptions(subMenu, "Exit");
            if(Validations.getValidOption(0, subMenu.length) == 0)break;
        }
    }

}
