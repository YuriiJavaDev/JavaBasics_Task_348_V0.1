### You're developing fleet management software for a transportation company. To ensure that all vehicles, whether cars, trucks, or buses, can receive the "move" command using a uniform standard, you need to establish a common protocol.

#### - Define such a protocol in the Movable video interface, which contains a single command: void move().

#### - Then create a Car class that will be mounted on one of your vehicles. This Car must fully conform to the Movable protocol. When your car issues the move() command, it should proudly announce on the screen: "Car is moving."

```Java
Public class FleetLauncherApp {
    public static void main(String[] args) {
        MovableCar = new Car(); // polymorphic type: accessed via interface
        car.move(); // output: Car is moving
    }
}
```
