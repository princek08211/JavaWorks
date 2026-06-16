import java.util.Scanner;

public class MatrixAdd  {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int rows, cols;

        System.out.println("Enter the number of rows:");
        rows = sc.nextInt();

        System.out.println("Enter the number of column:");
        cols = sc.nextInt();

        int [][] A = new int[rows][cols];
        int [][] B = new int[rows][cols];
        int [][] sum = new int[rows][cols];

        System.out.println("Enter the first matrix elements:");
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                A[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter the second matrix elements:");
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                B[i][j] = sc.nextInt();
            }
        }

        // Matrix Addition
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                sum[i][j] = A[i][j] + B[i][j];
            }
        }

        System.out.println("Sum of matrices:");
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                System.out.print(sum[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}