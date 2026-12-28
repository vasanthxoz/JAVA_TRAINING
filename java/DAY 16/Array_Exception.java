public class Array_Exception {
    public static void main(String[] args) {
        int [] numbers = {10,20,30};
        try{
            int result = 10/2;
            System.out.println(result);
            System.out.println(numbers[2]);
        }
        catch(ArithmeticException e){
            System.out.println("Cannot divided by zero");
        }
        try{
            System.out.println(numbers[6]);

        }
                
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid array index");
        }
        System.out.println("Program completed");
    }
}
