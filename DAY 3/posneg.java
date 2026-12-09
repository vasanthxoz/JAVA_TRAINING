import java.util.Scanner;
public class posneg {
    public static void main(String[] arg){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number:");
        int number=sc.nextInt();
        if(number>0){
            System.out.println("Positive");
        
        }
        else if(number==0){
            System.out.println("Zero");
        }
        else{
            System.out.println("Negative");
        }
        sc.close();
    }
}
