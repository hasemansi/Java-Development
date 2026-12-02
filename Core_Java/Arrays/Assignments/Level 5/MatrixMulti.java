import java.util.*;
public class MatrixMulti {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first Array : ");
        int[][] A = new int[2][3];
        for(int[] row : A){
            for(int i = 0; i < row.length; i++){
                row[i] = sc.nextInt();
            }
        }

        System.out.println("Enter second Array : ");
        int[][] B = new int[3][2];
        for(int[] row : B){
            for(int i = 0; i < row.length; i++){
                row[i] = sc.nextInt();
            }
        }

        System.out.println("Multiplication of two Array : ");
        int[][] C = new int[2][2];

        for(int i = 0; i < A.length; i++){
            for(int j = 0; j < B[0].length; j++){
                int sum = 0;
                for(int k = 0; k < A[0].length; k++){
                    sum += A[i][k] * B[k][j];
                }
                C[i][j] = sum;
            }
        }

        for(int i = 0; i < C.length; i++){
            for(int j = 0; j < C[i].length; j++){
                System.out.print(C[i][j] + " ");
            }
            System.out.println();
        }
    }
}
