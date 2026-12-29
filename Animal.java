
class Animal1 {

    void makeSound() {
        System.out.println("Animal makes a sound");
    }

    void eat() {
        System.out.println("Animal eats food");
    }
}

class Dog extends Animal1 {

    @Override
    void makeSound() {
        System.out.println("Dog barks");
    }

    @Override
    void eat() {
        System.out.println("Dog eats dog food");
    }
}

class Animal {

    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.makeSound(); // Output: Dog barks
        dog.eat();       // Output: Dog eats dog food
    }
}
