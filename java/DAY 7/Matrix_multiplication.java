import java.util.Scanner;
public class Matrix_multiplication {
    public static void main(String[] args) {
        
        // to get rows for matrix 1
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows for matrix 1 : ");
        int r1 = sc.nextInt();

        // to get column for matrix 1
        System.out.print("Enter columns for matrix 1 : ");
        int c1 = sc.nextInt();

        // to get rows for matrix 2
        System.out.print("Enter rows for matrix 2 : ");
        int r2 = sc.nextInt();

        // to get columns for matrix 2
        System.out.print("Enter columns for matrix 2 : ");
        int c2 = sc.nextInt();
        if(c1 != r2){
            System.out.println("Matrix multiplication is not  posiible");
        }
        else{
            // create matrices

            int[][] A = new int[r1][c1];
            int[][] B = new int[r2][c2];
            int[][] C = new int[r1][c2];

        
        // get first matrix element

        System.out.println("Enter 1st matrix: ");
        for (int i = 0; i < r1; i++){
            for (int j = 0; j< c1; j++){
                A[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enter 2nd matrix: ");
        for (int i = 0; i < r2; i++){
            for (int j = 0; j< c2; j++){
                B[i][j]=sc.nextInt();
            }
        }
        // perform matrix multiplication
        for (int i = 0; i < r1; i++){
            for (int j = 0; j< c2; j++){
                C[i][j]=0;
                for(int k = 0; k<c1; k++){
                    C[i][j]+=A[i][k] * B[k][j];
                }
            }
        }
        System.out.println("Multiplication result: ");
        for (int i = 0; i < r1; i++){
            for (int j = 0; j< c2; j++){
                System.out.print(C[i][j] + " ");
            }System.out.println();
        }sc.close();           
    }
        
    } 

}
