
public class NestedIf {

    public static void main(String[] args) {

        int number = 10;
        if (number > 0) {
            System.out.println("The number is positive.");

            if (number % 2 == 0) {
                System.out.println("The number is divisible by 2.");
            } else {
                System.out.println("The number is negative.");
            }
        } else {
            System.out.println("The number is odd.");
        }

    }
}
