
public class Diagonalsum1572 {
    public static int diagonalSum(int[][] mat) {
        int n = mat.length;
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += mat[i][i]; // primary diagonal

            if (i != n - i - 1) { // avoid double count
                sum += mat[i][n - i - 1]; // secondary diagonal
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        // int[][] mat = {
        //     {1, 2, 3}, 
        //     {4, 5, 6},
        //     {7, 8, 9}
        // };
           int[][] mat={
            {1,1,1,1},
            {1,1,1,1},
            {1,1,1,1},
            {1,1,1,1}
           };
        System.out.println("Diagonal Sum = " + diagonalSum(mat));
    }
}