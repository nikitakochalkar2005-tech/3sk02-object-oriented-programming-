
class ConsturctOverlodding {

    ConsturctOverlodding(int first_number, int second_number) {
        int add = first_number + second_number;
        System.out.println(add);
    }

    ConsturctOverlodding(int first_number, int second_number, int third_number) {
        int add = first_number + second_number + third_number;
        System.out.println(add);
    }

    public static void main(String args[]) {
        ConsturctOverlodding s = new ConsturctOverlodding(3, 4);
        ConsturctOverlodding s2 = new ConsturctOverlodding(21, 3, 1);

    }

}
