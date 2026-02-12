package org.loosecoupling;

import org.springframework.stereotype.Component;

@Component
public class RazorPay implements PaymentService {


    public void pay() {
        System.out.println("Payment done using RazorPay");
    }

    @Override
    public String toString() {
        return "RazorPay{}";
    }
}
