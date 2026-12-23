package payment.paymentFactory;

import payment.CardPayment;
import payment.CashOnDelivery;
import payment.PaymentMethod;
import payment.WalletPayment;

public class PaymentFactory {
    public static PaymentMethod creatCashOnDelivery(){
        return new CashOnDelivery();
    }
    public static PaymentMethod creatCard(String holder, String number, double limit){
        return new CardPayment(holder, number, limit);
    }
    public static PaymentMethod creatWallet(String phoneNumber, double balance){
        return new WalletPayment(phoneNumber, balance);
    }
}
