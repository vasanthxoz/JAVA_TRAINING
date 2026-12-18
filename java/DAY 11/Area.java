class AreaCalculator {
    public double calculateCircleArea(double r) {
        return 3.14 *(r * r);
    }

    public double calculateRectangleArea(double l, double b) {
        return l * b;
    }

    public double calculateSquareArea(double side) {
        return side * side;
    }

    public static void main(String[] args) {
        AreaCalculator calculator = new AreaCalculator();
        
        double r = 5.0;
        double l = 10.0;
        double b = 4.0;
        double side = 6.0;

        System.out.println("Area of Circle: " + calculator.calculateCircleArea(r));
        System.out.println("Area of Rectangle: " + calculator.calculateRectangleArea(l, b ));
        System.out.println("Area of Square: " + calculator.calculateSquareArea(side));
    }
}



