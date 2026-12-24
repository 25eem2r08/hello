package oop;

interface PaymentMethod {
    boolean pay(double amount);
}

class UpiPayment implements PaymentMethod {
    private final String upiId;

    UpiPayment(String upiId) {
        this.upiId = upiId;
    }

    public boolean pay(double amount) {
        System.out.println("Paid Rs " + amount + " via Upi with Upi Id " + upiId);
        return true;
    }
}

class CardPayment implements PaymentMethod {
    private final String lastFourDigits;

    CardPayment(String lastFourDigits) {
        this.lastFourDigits = lastFourDigits;
    }

    public boolean pay(double amount) {
        System.out.println("Paid Rs " + amount + " via Card with card ending with " + lastFourDigits);
        return true;
    }
}

class CashOnDelivery implements PaymentMethod {
    public boolean pay(double amount) {
        System.out.println("Paid Rs " + amount + " via Cash");
        return true;
    }
}

class Checkout {
    void placeOrder(double total, PaymentMethod method) {
        if (method.pay(total)) {
            System.out.println("Order confirmed!");
        }
    }
}

public class payment {
    public static void main(String[] args) {
        Checkout chkt = new Checkout();
        chkt.placeOrder(234.0, new UpiPayment("krishs@okaxis"));
        chkt.placeOrder(2123.0, new CardPayment("4454"));
        chkt.placeOrder(431.0, new CashOnDelivery());
    }
}