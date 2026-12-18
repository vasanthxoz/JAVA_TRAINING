public class Main {
    static int calculatearea(int length , int breadth){
        return length*breadth;
    }
    public static void main(String[] args) {
        int length =10;
        int breadth =20;
        int area = calculatearea(length,breadth);
        System.out.println("Area: "+area);
    }
}
