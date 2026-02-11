package org.tightcoupling;

public class Main {
    public static void main(String[] args) {

        RazorPay razorPay = new RazorPay();
        StripePay stripePay = new StripePay();
        PaymentManager paymentManager = new PaymentManager(stripePay);
        paymentManager.payUsingRazorPay();

    }



}