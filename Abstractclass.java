abstract class Shape {
    abstract double area();
}

class Circle extends Shape {
    int radius;

    Circle(int radius) {
        this.radius = radius;
    }

    double area() {
        return 3.14 * radius * radius;
    }
}

public class Abstractclass {
    public static void main(String[] args) {
        Shape s = new Circle(5);
        System.out.println("Area:" + s.area());

    }
}
