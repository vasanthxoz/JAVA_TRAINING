class Calculator{
    int Calculatoradd(int m1, int m2){
        return m1+m2;
    }
    int Calculatoradd(int m1,int m2,int m3){
        return m1+m2+m3;
    }
    double Calculatoradd(int m1,double m2 ){
        return m1+m2;
    }
}
public class Calculate {
    public static void main(String[] args) {
    Calculator c1 = new Calculator();
    int total1 = c1.Calculatoradd(85,90);
    int avg1 = total1/2;
    System.out.println("Total: "+total1+"  Average: "+avg1);
    int total2 = c1.Calculatoradd(85,90,91);
    int avg2 = total2/3;
    System.out.println("Total: "+total2+"  Average: "+avg2);
    double total3 = c1.Calculatoradd(85,90.9);
    double avg3= total3/2;
    System.out.println("Total: "+total3+" Average: "+avg3);
    
   
    }
}
