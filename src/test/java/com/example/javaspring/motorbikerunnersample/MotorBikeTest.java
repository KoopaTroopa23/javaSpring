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
}
