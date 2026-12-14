import java.util.Scanner;
public class Matrix_subtraction{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // to get rows

        System.out.print("Enter rows: ");
        int rows = sc.nextInt();
        //to get columns

        System.out.print("Enter columns: ");
        int columns = sc.nextInt();
        // create three matrices

        int[][] a = new int[rows][columns];
        int[][] b = new int[rows][columns];
        int[][] c = new int[rows][columns];
        // get first matrix element

        System.out.println("Enter first matrix: ");
        for(int i = 0; i<rows;i++){
            for(int j = 0; j<columns;j++){
                a[i][j] = sc.nextInt();
            }
        }
        // get second matrix

        System.out.println("Enter second matrix: ");
        for(int i = 0; i<rows;i++){
            for(int j = 0; j<columns;j++){
                b[i][j] = sc.nextInt();
            }
        }
        // perform matrix subtraction
        
        for(int i = 0; i<rows;i++){
            for(int j = 0; j<columns;j++){
                c[i][j] = a[i][j] - b[i][j];
            }
        }
        // print result matrix

        System.out.println("Subtraction  result: ");
          for(int i = 0; i<rows;i++){
            for(int j = 0; j<columns;j++){
                System.out.print(c[i][j]+" ");
            }System.out.println();
        }
        
        sc.close();

    }


}