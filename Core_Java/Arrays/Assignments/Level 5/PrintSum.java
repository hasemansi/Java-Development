import java.util.*;
public class PrintSum {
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

        for(int i = 0; i < arr.length; i++){
            for(int  j = 0; j < arr[i].length; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }


        //Row sum 
        System.out.println("Row sum : ");
        for(int[] row : arr){
            int sum = 0;
            for(int j = 0; j<row.length; j++) {
                sum += row[j];
            }
            System.out.println(sum);
        }

        //Column sum
        System.out.println("Column Sum : ");
        for(int j = 0; j < arr[0].length; j++){
            int sum = 0;
            for(int i = 0; i < arr.length; i++){
                sum += arr[i][j];
            }
            System.out.print(sum + " ");
        }
    }
}
