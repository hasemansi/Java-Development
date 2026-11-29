import java.util.*;
public class SquareArray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of array : ");
        int n = sc.nextInt();

        if(n < 0){
            System.out.println("Size of array must be greater than zero");
        }
        int[] arr = new int[n];

        for(int i = 0; i < n ; i++){
            System.out.println("Enter "+ (i+1) + " Elemet : ");
            arr[i] = sc.nextInt();
        }

        System.out.println("Original Array : ");
        System.out.println(Arrays.toString(arr));

        System.out.println("After Sqaure each element in an array : ");
        for(int x = 0; x<n; x++){
            arr[x] = (arr[x]) * (arr[x]);
        }
        System.out.println(Arrays.toString(arr));
    }
}
