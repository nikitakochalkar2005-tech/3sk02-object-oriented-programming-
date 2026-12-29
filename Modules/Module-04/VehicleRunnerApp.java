

class Vehicle {

    String brandName;

    void modelName(String vehicleName) {

        System.out.println(vehicleName.length());
    }
    void start() {
        System.out.println("Vehicle is starting");
    }
}

class bike extends Vehicle {

    void hasKickStart() {
        System.out.println("Bike has kick start");
    }
}

class VehicleRunnerApp {
    static void startVehicle(Vehicle vehicle) {
        vehicle.start();
    }

    public static void main(String args[]) {
        bike bike = new bike();
        //Vehicle bike1 = new bike(); 
        // bike1.hasKickStart(); // Compile-time error: bike1 ka reference type Vehicle (Parent class) hai,
        // isliye sirf Vehicle ki properties/methods access honge, child class bike ki nahi.
       // Vehicle vehicle = new Vehicle();
       // vehicle.hasKickStart(); // This line will cause a compile-time error because the Vehicle class does not have a hasKickStart() method.
        bike.modelName("Harley-Davidson");
        startVehicle(bike);
        bike.hasKickStart();
    }
}