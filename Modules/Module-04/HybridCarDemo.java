interface FastCharge{
    String ChargerName = "vivo charger";
    default void startCharging(){
        chargeName();
        System.out.println("FastCharger: Charging at 65W speed.");
    }
   private void chargeName(){
        System.out.println("charge name is = "+ ChargerName);
    }
}

interface SolarCharger{
    default void startCharging(){
        System.out.println("SolarCharger: Charging via Solar Panels");
    }
}

class HybridCar implements FastCharge , SolarCharger{
    
    public void startCharging(){
        FastCharge.super.startCharging();
        System.out.println("HybridCar: Switching to intelligent hybrid charging mode.");
    }

}

class HybridCarDemo {
    public static void main(String args[]){
        HybridCar hybridcar = new HybridCar();
        hybridcar.startCharging();
    }
}
