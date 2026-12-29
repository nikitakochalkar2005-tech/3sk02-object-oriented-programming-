interface Greeter{
    int add(int a, int b);
    default void logGreeting(){
        System.out.println("Greeting logged.");
    }
    static void printRules(){
        System.out.println("Always greet politely");
    }
}

class hello implements Greeter{
    public int add(int a, int b){
        return a + b;
    }

    public void  sayHello(String name){
        System.out.println("say hello");
    }
}

class FunctionInterface{
    public static void main(String args[]){
          
        Greeter calculator = (a, b) -> a * b;
        System.out.println("result is " + calculator.add(20, 30));
        hello k = new hello();
        k.sayHello("sss");
        Greeter.printRules();
        k.logGreeting();
    }
}