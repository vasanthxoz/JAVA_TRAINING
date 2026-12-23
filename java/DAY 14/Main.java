class Calculator{
    int add(int a, int b){
        return a+b;
    }
    int add (int a, int b, int c){
        return a+b+c;
    }
    double add(double a, double b){
        return a+b;
    }
    double add(int a,double b){
        return a+b;
    }
    double add(double b, int a){
        return b+a;
    }
}
public class Main {
    public static void main(String[] args) {
        Calculator c1 = new Calculator();
        System.out.println(c1.add(10,20));
        System.out.println(c1.add(10,20,30));
        System.out.println(c1.add(12.5,30.5));
        System.out.println(c1.add(12,30.5));
        System.out.println(c1.add(30.5,12));

    }
}
