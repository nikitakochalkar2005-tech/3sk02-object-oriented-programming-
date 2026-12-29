
class AreaOfCircle {

    int redius;
    double area;

    void calculateArea(int redius, int area) {
        this.redius = redius;
        this.area = 3.14 * redius * redius;
    }

    void displayArea() {
        System.out.println("Area of Circle is: " + area);
    }

    public static void main(String[] args) {
        AreaOfCircle circle = new AreaOfCircle();
        circle.calculateArea(5, 0);
        circle.displayArea();
    }
}
