package order;

public enum OrderStatus {
    PENDING("Waiting for payment"),
    PAID("Paid, waiting to be shipped"),
    SHIPPED("On the way to the customer"),
    DELIVERED("Delivered to the customer"),
    CANCELLED("Cancelled");

    private final String label;

    OrderStatus(String label){
        this.label = label;
    }
    public String getLabel(){
        return this.label;
    }
    public boolean canMoveTo(OrderStatus next){
//        if(this == PENDING && (next == PAID || next == CANCELLED)) return true;
//        else if(this ==  PAID && (next == SHIPPED || next == CANCELLED)) return true;
//        else return  (this == SHIPPED && next == DELIVERED);
        return switch (this){
            case PENDING -> next == PAID || next == CANCELLED;
            case PAID -> next == SHIPPED || next == CANCELLED;
            case SHIPPED -> next == DELIVERED;
            case DELIVERED , CANCELLED -> false;
        };
    }

}
