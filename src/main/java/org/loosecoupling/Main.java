package org.loosecoupling;


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.loosecoupling.PaymentManager;

public class Main {

    public static void main(String[] args) {

//        PaymentService paymentService = new StripPay();  //IOC
//        PaymentManager paymentManager = new PaymentManager(paymentService);
//        paymentManager.pay();
//
//        PaymentService paymentService1 = new RazorPay();
//        PaymentManager paymentManager1 = new PaymentManager(paymentService1);
//        paymentManager1.pay();


    ApplicationContext applicationContext =  new ClassPathXmlApplicationContext("applicationContext.xml");

    PaymentManager paymentManager = applicationContext.getBean("paymentManager",PaymentManager.class);
    paymentManager.pay();

    }

}
