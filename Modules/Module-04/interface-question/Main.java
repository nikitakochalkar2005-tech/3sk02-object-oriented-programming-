public class Main {
    public static void main(String[] args) {
        MathOperation add = (a, b) -> a + b;
        MathOperation multiply = (a, b) -> a * b;

        System.out.println(add.operate(5, 10));
        
        System.out.println(multiply.operate(5, 10));

    }
}
