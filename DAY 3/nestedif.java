import java.util.Scanner;
public class nestedif{
    public static void main(String[] arg){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your marks:");
        int marks=sc.nextInt();
        if(marks>=35){
            System.out.println("PASS");
            if(marks>=75){
                System.out.println("DISTINCTION");

            }else{
                System.out.println("NOT A DISTINCTION");
            }
        }else{
            System.out.println("FAIL");
        }
        sc.close();
    }

}