package org.example;


import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("electric")
@Primary
@Scope("prototype")
public class ElectricCar implements SpareConfig{

    public ElectricCar(){
        System.out.println("Creating ElectricCar");
    }
    @Override
    public void engineStart() {
        System.out.println("Running Electric Car");
    }
}
