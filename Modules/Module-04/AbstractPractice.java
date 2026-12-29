abstract class Appliance{
    String brand;
    Appliance(String brand){
        this.brand = brand;
    }
    abstract void turnOn();
    void showBrand(){
        System.out.println(this.brand);
    }
}

class Fan extends Appliance{
    Fan(String brand){
        super(brand);
    }
    void turnOn(){
        System.out.println("fan is spinning");
    }
}

class AbstractPractice{
    public static void main(String args[]){
        Appliance app = new Fan("bajaj");
        app.showBrand();
        app.turnOn();
    }
}