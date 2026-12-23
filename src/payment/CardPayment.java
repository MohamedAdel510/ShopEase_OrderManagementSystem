package payment;

public class CardPayment implements PaymentMethod{

    private String cardHolderName;
    private String cardNumber;
    private double availableLimit;

    public String getCardHolderName() {
        return cardHolderName;
    }

    public void setCardHolderName(String cardHolderName) {
        if(cardHolderName == null || cardHolderName.isBlank()){
            throw new IllegalArgumentException("Card Holder Name is required");
        }
        this.cardHolderName = cardHolderName;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public CardPayment(String cardHolderName, String cardNumber, double availableLimit) {
        setCardHolderName(cardHolderName);
        setCardNumber(cardNumber);
        setAvailableLimit(availableLimit);
    }

    public void setCardNumber(String cardNumber) {
       if(cardNumber == null || !cardNumber.matches("\\d{16}")){
           throw new IllegalArgumentException("Card number must be 16 digits");
       }
       this.cardNumber = cardNumber;
    }

    public double getAvailableLimit() {
        return availableLimit;
    }

    public void setAvailableLimit(double availableLimit) {
        if(availableLimit <= 0 ){
            throw new IllegalArgumentException("Available limit must be grater than 0");
        }
        this.availableLimit = availableLimit;
    }

    @Override
    public String getName() {
        return "Card number: ***********" + cardNumber.substring(12, 15);
    }

    @Override
    public double calculateFee(double orderTotal) {
        return 2.0d * orderTotal / 100.0d;
    }

    @Override
    public boolean pay(double amount) {
        if(amount > 0 && amount <= availableLimit){
            availableLimit -= amount;
            return true;
        }
        return false;
    }
}
