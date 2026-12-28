import java.util.Scanner;
public class Throws_Exception {
    static void checkage(int age) throws java.lang.Exception {
        if(age < 18){
            throw new java.lang.Exception("Not eligible");
        }
        System.out.println("Eligible to registration");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        try{
            checkage(age);
        }
        catch(java.lang.Exception e){
            System.out.println("Error");
        }
        sc.close();
    }
}
