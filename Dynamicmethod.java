class vehicle {
    public void drive() {
        System.out.println("Driving vehicle");
    }
}

class Car extends vehicle {
    public void drive() {
        System.out.println("Driving a car");
    }
}

class Truck extends vehicle {
    public void drive() {
        System.out.println("Driving a truck");
    }
}

public class Dynamicmethod {
    public static void main(String[] args) {
        vehicle ref;
        ref = new Car();
        ref.drive();
        ref = new Truck();
        ref.drive();
        ref = new vehicle();
        ref.drive();
    }
}
