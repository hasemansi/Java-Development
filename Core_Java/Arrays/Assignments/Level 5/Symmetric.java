import java.util.*;
public class Symmetric {
    static boolean isSymmetric(int[][] arr) {
        int n = arr.length;

        // must be square
        for (int[] row : arr) {
            if (row.length != n) {
                return false;
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {      // only check pairs once
                if (arr[i][j] != arr[j][i]) {
                    return false;                  // first mismatch: stop
                }
            }
        }
        return true;                               // no mismatch found
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter row size: ");
        int row = sc.nextInt();
        System.out.println("Enter column size: ");
        int column = sc.nextInt();

        int[][] x = new int[row][column];

        System.out.println("Enter Array Elements : ");
        for(int[] r : x){
            for(int i = 0; i<r.length; i++){
                r[i] = sc.nextInt();
            }
        }

        System.out.println("Array : ");
        for(int[] r : x){
            for(int i = 0; i<r.length; i++){
                System.out.print(r[i] + " ");
            }
            System.out.println();
        }

        if(isSymmetric(x)){
            System.out.println("Matrix is Symmetric...");
        }
        else{
            System.out.println("Matrix is not Symmetric...");
        }
    }
}
