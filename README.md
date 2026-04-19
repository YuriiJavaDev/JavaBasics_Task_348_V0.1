# Fleet Management: Protocol Abstraction (JavaBasics_Task_348_V0.1)

## 📖 Description
In industrial-grade software, uniformity is the key to scalability. This project implements a **Standardized Movement Protocol** using the `Movable` interface. By defining a single `move()` method, we establish a contract that all transport modules must follow. The `Car` class serves as a concrete implementation of this protocol. This architectural pattern allows the fleet management system to control diverse vehicle types through a single, unified interface, promoting loose coupling and high modularity.

## 📋 Requirements Compliance
- **Protocol Definition**: Created the `Movable` interface to serve as a global movement standard.
- **Contract Fulfillment**: Implemented the mandatory `move()` method in the `Car` class.
- **Polymorphic Access**: Demonstrated the ability to control a concrete object through its interface type.
- **Encapsulated Feedback**: Ensured the specific implementation provides clear visual confirmation of the action.

## 🚀 Architectural Stack
- Java 8+ (Interfaces, Implementation, Polymorphism)

## 🏗️ Implementation Details
- **Movable**: The interface defining the universal movement contract.
- **Car**: A concrete implementation representing a basic transport unit.
- **FleetLauncherApp**: The system entry point verifying protocol compliance.

## 📋 Expected result
```text
Car is moving.
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_348/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── FleetLauncherApp.java
    │                 └── transport/
    │                     ├── modules/
    │                     │   └── Car.java
    │                     └── protocols/
    │                         └── Movable.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.transport.protocols.Movable;
import com.yurii.pavlenko.transport.modules.Car;

public class FleetLauncherApp {

    public static void main(String[] args) {

        Movable car = new Car();

        car.move();
    }
}
```
```java
package com.yurii.pavlenko.transport.protocols;

public interface Movable {
    void move();
}
```
```java
package com.yurii.pavlenko.transport.modules;

import com.yurii.pavlenko.transport.protocols.Movable;

public class Car implements Movable {

    @Override
    public void move() {
        System.out.println("Car is moving.");
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
