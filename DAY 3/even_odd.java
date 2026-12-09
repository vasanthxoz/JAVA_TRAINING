import java.util.Scanner;
public class even_odd {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number:");
        int number=sc.nextInt();
        String result=(number%2==0)? "Even":"Odd";
        System.out.println(result);
    }
    
}
