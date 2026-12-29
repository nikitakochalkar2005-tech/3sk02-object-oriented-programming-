class Animal{
    String eat;
    Animal(String eat){
        this.eat = eat;
    }
    void makeSound(){
        System.out.println("animal make a sound:");
    }
     void eatFood(){
        System.out.println("animal can eat");
     }
}

class Dog extends Animal{
    Dog(String sound){
        super(sound);
    }
    void makeSound(){
        System.out.println(" dog barks");
    }
    void eatFood(){
        System.out.println("dog eat meat");
    }

}

class DispatchTest{
    public static void main(String args[]){
        Animal dog = new Dog("break1");
        dog.makeSound();
        dog.eatFood();

    }
}