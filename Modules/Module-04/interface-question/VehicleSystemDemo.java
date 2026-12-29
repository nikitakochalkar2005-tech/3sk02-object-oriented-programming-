interface Vehicle{
    int MaxSpeed = 120;
    void drive();
}

interface Electric extends Vehicle{
    void charge();
}

class ElectricBike implements Electric{
   public void drive(){
    System.out.println(" speed of vehicle can drive it = "+ MaxSpeed);
   }
   public void charge(){
    System.out.println("electric bike required 65W charger");
   }
}

class VehicleSystemDemo{
    public static void main(String args[]){
        ElectricBike bike = new ElectricBike();
        bike.drive();
        bike.charge();
    }
}