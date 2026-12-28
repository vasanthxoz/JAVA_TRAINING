import java.util.Scanner;
public class Product_Exception {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Quantity: ");
        int quantity = sc.nextInt();
        if(quantity <=0){
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
        System.out.println("Total price: "+ quantity*100);

        
    }
    
}
