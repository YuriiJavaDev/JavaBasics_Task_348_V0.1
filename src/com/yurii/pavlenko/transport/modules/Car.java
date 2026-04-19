package com.yurii.pavlenko.transport.modules;

import com.yurii.pavlenko.transport.protocols.Movable;

/**
 * Concrete car module that follows the Movable protocol.
 */
public class Car implements Movable {

    /**
     * Fulfilling the Movable contract with specific output.
     */
    @Override
    public void move() {
        System.out.println("Car is moving.");
    }
}