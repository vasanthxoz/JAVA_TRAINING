import java.util.Scanner;
public class Bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter balance: ");
        int bal = sc.nextInt();
        System.out.print("Enter withdrawal amount: ");
        int withdraw = sc.nextInt();
    
        try{
            if(withdraw > bal || withdraw<=0){
                throw new IllegalArgumentException("Invalid");
            }
            System.out.println("Remaining balance :"+(bal-withdraw));
        }
        catch(IllegalArgumentException a){
            System.out.println(a.getMessage());
        }
        finally{
            System.out.println("Thank you!");
            sc.close();
        }
        
    
    }
}
