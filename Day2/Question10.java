import java.util.*;

public class Question10 {
    public static void main(String[] args) {
        int[][] A = {{1,2},{3,4}};
        int[][] B = {{5,6},{7,8}};

        int[][] C = multiply(A, B);

        for (int[] row : C)
            System.out.println(Arrays.toString(row));
    }

    public static int[][] multiply(int[][] A, int[][] B) {
        int m = A.length, n = A[0].length, p = B[0].length;

        if (n != B.length) {
            System.out.println("Cannot multiply matrices");
            return null;
        }

        int[][] C = new int[m][p];

        for (int i = 0; i < m; i++)
            for (int j = 0; j < p; j++)
                for (int k = 0; k < n; k++)
                    C[i][j] += A[i][k] * B[k][j];

        return C;
    }
}