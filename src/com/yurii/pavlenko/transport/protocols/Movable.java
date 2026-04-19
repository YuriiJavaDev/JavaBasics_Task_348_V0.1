package com.yurii.pavlenko.transport.protocols;

/**
 * Universal protocol for any entity that supports movement.
 */
public interface Movable {
    /**
     * Standard command to initiate movement.
     */
    void move();
}