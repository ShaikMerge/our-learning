package org.loosecoupling;



import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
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

       //Using xml based
    ApplicationContext applicationContext =  new ClassPathXmlApplicationContext("applicationContext.xml");

    PaymentManager paymentManager = applicationContext.getBean("paymentManager",PaymentManager.class);
    paymentManager.pay();

        //using java based configuration
        ApplicationContext applicationContextwithConfigurationClass  = new AnnotationConfigApplicationContext(AppConfig.class);
        RazorPay  razorPay = applicationContextwithConfigurationClass.getBean("razorPay", RazorPay.class);
        System.out.println(razorPay);

        //using component scanning
        ApplicationContext applicationContextwithComponentScanning = new AnnotationConfigApplicationContext("org.loosecoupling");


       RazorPay  razorPay2  = applicationContextwithComponentScanning.getBean("razorPay", RazorPay.class);
        System.out.println(razorPay2);




    }

}
