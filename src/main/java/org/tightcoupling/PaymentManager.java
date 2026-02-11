package org.tightcoupling;

public class PaymentManager {

    private StripePay stripePay;

    public PaymentManager(StripePay stripePay) {
        this.stripePay = stripePay;
    }

    public void payUsingRazorPay() {
        stripePay.pay();
    }

}
