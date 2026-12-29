
interface SmartVehicle {

    public static final int MAX_SPEED = 120;

    abstract void chargeBattery(int percentage);

    static boolean isSpeedAllowed(int currentSpeed) {
        if (currentSpeed >= 0 && currentSpeed <= MAX_SPEED) {
            return true;
        } else {
            return false;
        }
    }
     default void runDiagnostics(String vehicleName);   
}
