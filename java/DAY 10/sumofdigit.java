import java.util.Scanner;
public class sumofdigit {
    static int sum;
    static int  sumofDigit(int n){
        if(n==0){
            return 0;
        }
        int digit=n%10;
        return digit+sumofDigit(n/10);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int num=sc.nextInt();
        int result=sumofDigit(num);
        System.out.println("result: "+result);
        sc.close();
    }
    
    
    
}
