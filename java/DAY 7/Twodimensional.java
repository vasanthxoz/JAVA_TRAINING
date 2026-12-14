import java.util.Scanner;
public class Twodimensional {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //get number of rows
        System.out.print("Enter rows: ");
        int rows = sc.nextInt();

        // get number of columns
        System.out.print("Enter columns: ");
        int columns = sc.nextInt();

        //create 2D array
        int[][]arr = new int [rows] [columns];

        //get array elements
        System.out.println("Enter array elements: ");
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < columns; j++){
                arr[i][j] = sc.nextInt();
                
            }
            
        }
        System.out.println("2D Array: ");  
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < columns; j++){
                System.out.print(arr[i][j]+ " ");
            }
            System.out.println();
            sc.close();
        }
    }
}
