package org.example;

import org.springframework.stereotype.Component;

@Component
public class Engine implements SpareConfig {


    public Engine(){
        System.out.println("Creating Engine");
    }
    @Override
    public void engineStart(){
        System.out.println("Engine is getting started");
    }
}
