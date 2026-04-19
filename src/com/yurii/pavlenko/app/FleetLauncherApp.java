package com.yurii.pavlenko.app;

import com.yurii.pavlenko.transport.protocols.Movable;
import com.yurii.pavlenko.transport.modules.Car;

/**
 * Demonstrates communication through the Movable protocol.
 */
public class FleetLauncherApp {

    public static void main(String[] args) {
        // Accessing the object through its interface "protocol"
        Movable car = new Car();

        // Executing the standard command
        car.move();
    }
}