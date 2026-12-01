import java.util.*;
public class PrintArray{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3];

        System.out.println("Enter Elements of Array : ");
        for(int[] row : arr){
            for(int j = 0; j < row.length; j++){
                row[j] = sc.nextInt();
            }
        }

        System.out.println("Array : ");
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[i].length; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}