package org.example.config;


import org.example.*;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.*;

@Configuration
@ComponentScan("org.example")
public class AppConfig {

//    Method name is bean name
//    by default name is method name
//    @Bean
//    public Desktop desktop(){
//        return new Desktop();
//    }
    //@Bean(name="desk")
//    @Bean(name={ "desk","com","machine"})
//    @Bean
//    @Scope("prototype")
//    public Desktop desktop(){
//        return new Desktop();
//    }

//    Qualifier -> mentioning the class which we need to use

//    @Bean
//    public Car car(SpareConfig spareConfig){  // @Qualifier("engine")
//
//        Car car = new Car();
//        car.setModelNumber(55645);
//        car.setSpareConfig(spareConfig);
//        return car;
//    }
//
//    @Bean
//    @Primary
//    public ElectricCar electricCar(){
//        return new ElectricCar();
//    }
//
//    @Bean
//    public Engine engine(){
//        return new Engine();
//    }
}
