class Area{
    double CalculateArea(){
        System.out.println("Area of shape");
        return 0;
    }
}
class Circle extends Area{
    double radius;
    Circle(double r){
        radius = r;
    }
    @Override
    double CalculateArea(){
        double area = 3.14 *radius*radius;
        System.out.println("Area of Circle: "+area);
        return area;
    }
}
class Rectangle extends Area{
    double length,breadth;
    Rectangle(double l,double b){
        length = l;
        breadth = b;
    }
    @Override
    double CalculateArea(){
        double area = length*breadth;
        System.out.println("Area of Rectangle: "+area);
        return area;
    }
}
class Triangle extends Area{
    double base,height;
    Triangle(double b, double h){
        base = b;
        height = h;
    }
    @Override
    double CalculateArea(){
        double area = 0.5*base*height;
        System.out.println("Area of Triangle: "+area);
        return area;
    }
}


public class Shape {
    public static void main(String[] args) {
        Area s;
        s = new Circle(7);
        double CircleArea = s.CalculateArea();

        s = new Rectangle(10, 40);
        double RectangleArea = s.CalculateArea();

        s = new Triangle(55,70);
        double TriangleArea = s.CalculateArea();

        if(CircleArea > RectangleArea && CircleArea>TriangleArea){
            System.out.println("Area of a circle is largest: "+CircleArea);
        }
        else if(TriangleArea > CircleArea && TriangleArea > RectangleArea){
            System.out.println("Area of a triangle is largest: "+TriangleArea);
        }
        else{
            System.out.println("Area of a rectangle is largest: "+RectangleArea);
        }
    }
}