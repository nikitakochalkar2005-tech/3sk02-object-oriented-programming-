abstract class Animal{
    void sound(){
        System.out.println("animal make sound");
    }
    abstract void animalName();
}

class Dog extends Animal{
    @Override
    void animalName(){
        System.out.println("animal name is dog:");
    }

}

class AbstractAnimal{
    public static void main(String[] args){
        Dog animal = new Dog();
        animal.animalName();
        animal.sound();
    }
}