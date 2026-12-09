import java.util.Scanner;
public class eligibletovote {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your age:");
        int age=sc.nextInt();
        System.out.println("Are you a citizen of this country(yes/no)");
        String citizen=sc.next();
        System.out.println(citizen);
        System.out.println(age);

        if(age>=18){
            if(citizen.equals(citizen)){
                System.out.println("You are eligible to vote for this country");

            }else{
                System.out.println("You are not eligible to vote for this country");
            }
        
        }
        else{
            System.out.println("You are not eligible to vote you need to attain age greater than or equal t 18");
        }sc.close();
        }

    }

