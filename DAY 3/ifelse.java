import java.util.Scanner;
public class ifelse{
    public static void main(String[] arg){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your marks:");
        int marks=sc.nextInt();
        if(marks>=35){
            System.out.println("PASS");
        }else{
            System.out.println("FAIL");
        }
        sc.close();
    }

}