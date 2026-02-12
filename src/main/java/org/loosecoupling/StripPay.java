package org.loosecoupling;

import org.springframework.stereotype.Component;

@Component
public class StripPay implements   PaymentService {

        public void pay() {

            System.out.println("Payment done using StripPay");
        }

}
