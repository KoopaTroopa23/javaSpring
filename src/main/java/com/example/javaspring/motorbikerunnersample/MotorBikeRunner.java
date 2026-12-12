package com.example.javaspring.motorbikerunnersample;

public class MotorBikeRunner {
    public static void main(String[] args) {
        MotorBike ducati = new MotorBike("Ducati");     // new instances  (step 4)      brand:("Ducati");  is a constructor
        MotorBike honda = new MotorBike("Honda");

        ducati.start();             // calls a method on that object
        honda.start();

        ducati.stop();
        honda.stop();

        ducati.setSpeed(100);
        honda.setSpeed(100);


    }
}
