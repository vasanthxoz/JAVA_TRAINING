import java.util.Scanner;
public class leap {
    public static void main(String[] arg){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the year:");
        int number=sc.nextInt();
        if(number%4==0&& number%100!=0){
            System.out.println("Leap year");
        }else{
            System.out.println("Not a leap year");
        }sc.close();
    }
}
