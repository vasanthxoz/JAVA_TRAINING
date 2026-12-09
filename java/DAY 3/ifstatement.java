import java.util.Scanner;
public class ifstatement{
    public static void main(String[] arg){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your age:");
        int age=sc.nextInt();
        if(age>=18){
            System.out.println("Eligible to vote");
        }else{
            System.out.println("Not eligible to vote");
        }
        sc.close();
    }

}