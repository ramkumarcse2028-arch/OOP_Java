interface Vehicle {

    // Abstract method
    void start();

    // Default method
    default void stop() {
        message();
        System.out.println("Vehicle stopped");
    }

    // Static method
    static void info() {
        System.out.println("Vehicle Interface");
    }

    // Private method
    private void message() {
        System.out.println("Stopping vehicle...");
    }
}

class Car implements Vehicle {

    @Override
    public void start() {
        System.out.println("Car started");
    }
}

public class InterfaceAllMethod {

    public static void main(String[] args) {

        Car c = new Car();

        c.start();
        c.stop();

        Vehicle.info();
    }
    
}
/*
Abstract method → Implementing class must provide
 implementation (unless it is abstract).
Default method → Implementing class can override it.
Static method → Call using the interface name.
Private method → Accessible only inside the interface.

 */