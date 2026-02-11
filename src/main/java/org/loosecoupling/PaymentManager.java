package org.loosecoupling;

public class PaymentManager {

    //DEPENDENCY INJECTION -> SETTER, CONSTURU

    private PaymentService paymentService;

    public PaymentManager(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void pay() {
        paymentService.pay();
    }

}
