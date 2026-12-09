import java.util.Scanner;
public class bill {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the amount:");
        float amount=sc.nextFloat();
        System.out.print("Enter the membership type(regular/premium)");
        String membership_type=sc.next();
        if(amount>=5000){
            if("premium".equals(membership_type)){
                amount-=amount*0.2;
                System.out.println("discount was 20%");
            }
            
        else if("regular".equals(membership_type)){
            amount-=amount*0.1;
            System.out.println("discount was 10%");
        }
        }else{
            if(amount>=2000){
                amount-=amount*0.05;
                System.out.println("discount was 5%");

            }
        }
        System.out.println("The final bill amount:"+amount);
        sc.close();
    }
    
}
