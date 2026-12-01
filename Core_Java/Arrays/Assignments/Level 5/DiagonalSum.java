import java.util.*;
public class DiagonalSum {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3];

        System.out.println("Enter elements of an array : ");
        for(int[] row : arr){
            for(int j = 0; j < row.length; j++){
                row[j] = sc.nextInt();
            }
        }

        System.out.println("Diagonal sum of an Array : ");
        int sum = 0;
        int secSum = 0;
        int n = arr.length;
        for(int i = 0; i < n; i++){
           
            for(int j = 0; j < arr[i].length; j++){
                if(i == j){
                    sum += arr[i][j];
                }

                if(i + j == n - 1){
                    secSum += arr[i][j];
                }
            }
        }
        System.out.println("Diagonal Sum : " + sum);
        System.out.println("Secondary Diagonal Sum : " + secSum);
    }
}
