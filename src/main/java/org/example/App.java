package org.example;

import org.example.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class App
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );

        // XML Approach
        // created container and create objects of spring.xml
//        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
//
////        Car car = (Car) context.getBean("car",Car.class);
//        Car car = context.getBean("car",Car.class);
//        car.start();
//        System.out.println("CarModel number : "+car.getModelNumber());


        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);


//        Desktop desktop = context.getBean(Desktop.class);
//        Desktop d2 = context.getBean(Desktop.class);
//        desktop.compile();
//        d2.compile();

        Car car = context.getBean(Car.class);
//        car.setModelNumber(849499);
        System.out.println(car.getModelNumber());
        car.start();

    }
}
