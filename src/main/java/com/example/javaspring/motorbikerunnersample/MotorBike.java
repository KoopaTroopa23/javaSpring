package com.example.javaspring.motorbikerunnersample;

public class MotorBike {


        // State of Object  -  private makes it encapsulation
        private String brand;         // fields  (step 1, make fields) Field: stores a piece of data the object has.
        private int speed;            // State of MotorBike, field



        public MotorBike (String brand) {            // constructor (step 2) Constructor: sets that data when the object is first created.
            this.brand = brand;
            this.speed = 0;

        }

        // Action of Object
        void start () {                   // start method      (step 3, make methods)
        System.out.println(brand + " " + "started");
        }

        void stop () {                  // stop method
            System.out.println(brand + " " + "stopped");
        }

        void setSpeed (int speed) {                                            // setter
            this.speed = speed;      // accelerating method
            System.out.println(brand + " " + speed);
        }

        public int getSpeed() {      // getter — lets a test check speed's current value
            return speed;
        }


       // Getter = a method that returns a private field's value (since outside code can't read it directly) — e.g. getSpeed() returns speed. and used for JUNIT tests
       // Setter = a method that changes a private field's value — setSpeed(int speed).
}
