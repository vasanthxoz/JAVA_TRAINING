import java.util.Scanner;
public class largestthreenum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the first number:");
        int num1=sc.nextInt();
        System.out.print("Enter the second number:");
        int num2=sc.nextInt();
        System.out.print("Enter the third number:");
        int num3=sc.nextInt();
        if(num1>num2){
            if(num1>num3){
                
                System.out.println("The fist number was the largest number:");

            }
        }else if(num2>num1){
            if(num2>num3){
                System.out.println("The second number was the largest number");
            }
        }if(num3>num1){
            if(num3>num2){
                System.out.println("The third number was the largest number");
            }
        }else{
            System.out.println("numbers may be equal or invalid");
        }sc.close();
        
    }
}
