import java.util.Scanner;
class InvalidMarksException extends java.lang.Exception{
    InvalidMarksException(String message){
        super(message);
    }
}
public class Student{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the mark: ");
        int mark = sc.nextInt();
        try{
            if (mark > 100 || mark <=0){
                throw new InvalidMarksException("Invalid mark");
            }
            if(mark >=35){
                System.out.println("Pass");
            }
            System.out.println("Fail");
        }
        catch(InvalidMarksException a){
            System.out.println(a.getMessage());
        }
        
    }
}