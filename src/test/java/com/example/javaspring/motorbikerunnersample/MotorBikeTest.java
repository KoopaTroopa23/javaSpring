package com.example.javaspring.motorbikerunnersample;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class MotorBikeTest {

    @Test
    void newMotorBike_startsAtZeroSpeed() {
        MotorBike ducati = new MotorBike("Ducati");
        assertEquals(0, ducati.getSpeed());
    }

    @Test
    void setSpeed_updatesSpeed() {
        MotorBike ducati = new MotorBike("Ducati");
        ducati.setSpeed(50);
        assertEquals(50, ducati.getSpeed());
    }

    @Test 
    void hondaMotorBike_startsAtZeroSpeed() {
        MotorBike honda = new MotorBike("Honda");
        assertEquals(0, honda.getSpeed());
    }

    @Test 
    void hondaSetSpeed_UpdatesSpeed() {
        MotorBike honda = new MotorBike("Honda");
        honda.setSpeed(75);
        assertEquals(75, honda.getSpeed());
    }
}
