class Shape {

    void calculateArea() {
        System.out.println("Area of Shape");
    }
}

class Circle extends Shape {

    double radius;

    Circle(double r) {
        radius = r;
    }

    @Override
    void calculateArea() {
        double area = 3.14 * radius * radius;
        System.out.println("Circle Area: " + area);
    }
}

class Rectangle extends Shape {

    double length, breadth;

    Rectangle(double l, double b) {
        length = l;
        breadth = b;
    }

    @Override
    void calculateArea() {
        double area = length * breadth;
        System.out.println("Rectangle Area: " + area);
    }
}

class Triangle extends Shape {

    double base, height;

    Triangle(double b, double h) {
        base = b;
        height = h;
    }

    @Override
    void calculateArea() {
        double area = 0.5 * base * height;
        System.out.println("Triangle Area: " + area);
    }
}

public class Area {

    public static void main(String[] args) {

        Shape s;

        s = new Circle(7);
        s.calculateArea();

        s = new Rectangle(10, 5);
        s.calculateArea();

        s = new Triangle(8, 6);
        s.calculateArea();
    }
}
