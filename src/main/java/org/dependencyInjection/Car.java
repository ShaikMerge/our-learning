package org.dependencyInjection;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car {

    @Autowired
    public  Engine engine;

    private String txt = "txt";



    public Car( ) {

    }


    public void start() {
       engine.start();
   }


}
