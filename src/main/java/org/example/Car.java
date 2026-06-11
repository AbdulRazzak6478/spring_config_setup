package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Car {

    @Value("6478")
    private int modelNumber;
    private String color;

    public SpareConfig getSpareConfig() {
        return spareConfig;
    }

    public void setSpareConfig(SpareConfig spareConfig) {
        this.spareConfig = spareConfig;
    }

    //    private Engine engine;
    @Autowired  // for connecting objects
    @Qualifier("engine")  ///  for auto wire selection

    private SpareConfig spareConfig;


//    public Engine getEngine() {
//        return engine;
//    }
    public Car(){
        System.out.println("Creating Car");
    }


//    public Car(int modelNumber, Engine engine) {
//        this.modelNumber = modelNumber;
//        this.engine = engine;
//    }

//    public void setEngine(Engine engine) {
//        this.engine = engine;
//    }


    public int getModelNumber(){
        return modelNumber;
    }
    public void start()
    {
        spareConfig.engineStart();
        System.out.println("Car started");
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setModelNumber(int modelNumber){
        System.out.println("Car setModelNumber");
        this.modelNumber = modelNumber;
    }

}
