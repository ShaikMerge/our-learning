package org.dependencyInjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {


public static void main(String[] args) {
//    Engine engine = new Engine();
//    Car car = new Car(engine);

    ApplicationContext applicationContext = new AnnotationConfigApplicationContext("org.dependencyInjection.");

    Car car = applicationContext.getBean("car", Car.class);
    car.start();

}


}
