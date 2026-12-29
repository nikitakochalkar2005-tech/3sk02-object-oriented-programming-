class Animal{
 void eat(){
    System.out.println("animal can eat");
 }


}

class Dog extends Animal{
    //void eat(){
     // System.out.println("dog khana kha raha hai:");

   // }
}

class fish  extends Animal{
   void eat(){
      System.out.println("fish pani ke andar khana khati hai:");
   }
}

class Main{ 
  static void FeedAnimal(Animal animal){
     animal.eat();
   }
public static void main(String args[]){
   Dog dog = new Dog();
   Animal 
   FeedAnimal(dog);
}
}

  
