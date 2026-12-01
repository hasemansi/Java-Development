import java.util.*;
public class MatrixAdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] a = new int[2][2];
        int[][] b = new int[2][2];

        System.out.println("Enter first Array Elements : ");
        for(int[] row : a){
            for(int  i = 0; i < row.length; i++){
                row[i] = sc.nextInt();
            }
        }

        System.out.println("Enter second Array Elements : ");
        for(int[] row : b){
            for(int  i = 0; i < row.length; i++){
                row[i] = sc.nextInt();
            }
        }

        System.out.println("First Array : ");
        for(int i = 0; i < a.length; i++){
            for(int j = 0; j < a[i].length; j++){
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
       
        System.out.println("Second Array : ");
        for(int i = 0; i < b.length; i++){
            for(int j = 0; j < b[i].length; j++){
                System.out.print(b[i][j] + " ");
            }
            System.out.println();
        }

        int[][] arraySum = new int[2][2];
        for(int i = 0; i < b.length; i++){
            for(int j = 0; j < b[i].length; j++){
               arraySum[i][j] = a[i][j] + b[i][j];
            }
        }

        System.out.println("Matrix Sum Array : ");
        for(int i = 0; i < arraySum.length; i++){
            for(int j = 0; j < arraySum[i].length; j++){
                System.out.print(arraySum[i][j] + " ");
            }
            System.out.println();
        }

    }
}
