import java.util.Scanner;
public class largestnum{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter fisrt number:");
        int num1=sc.nextInt();
        System.out.println("Enter second number");
        int num2=sc.nextInt();
        
        if(num1>num2){
            System.out.println("Number 1 is greater than number 2");
        }
        else if(num1==num2){
            System.out.println("Both numbers are equal");
        }
        else{
            System.out.println("Number 2 is greater than number 1");
        }
        sc.close();
      
    }
}