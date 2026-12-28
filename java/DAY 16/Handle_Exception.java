import java.util.Scanner;
public class Handle_Exception {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Salary: ");
        int salary = sc.nextInt();
        System.out.print("Enter bonus: ");
        int bonus  = sc.nextInt();
        try{
            int check = salary/bonus;
            System.out.println("Total salary: "+(salary+bonus));
        }
        catch(ArithmeticException e){
            System.out.println("Error");
        }
        System.out.println("Program completed");
    }
}
