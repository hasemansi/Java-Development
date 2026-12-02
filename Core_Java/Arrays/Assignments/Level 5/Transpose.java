import java.util.*;
public class Transpose {

    static void printMatrix(int[][] m){
        for (int[] row : m) {
            for (int x : row) {
                System.out.print(x + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("How many number of rows : ");
        int r = sc.nextInt();

        System.out.println("How many number of columns : ");
        int c = sc.nextInt();

        int[][] A = new int[r][c];
        int[][] T = new int[c][r];

        System.out.println("Enter Array Elements : ");
        for(int[] row : A){
            for(int i = 0; i < row.length; i++){
                row[i] = sc.nextInt();
            }
        }
        System.out.println("Array of Matrix");
        printMatrix(A);

        System.out.println("Transpose Of an Matrix : ");
        for(int i = 0; i < A.length; i++){
            for(int j = 0; j < A[0].length; j++){
               T[j][i] = A[i][j];
            }
        }
        printMatrix(T);
    }
}
