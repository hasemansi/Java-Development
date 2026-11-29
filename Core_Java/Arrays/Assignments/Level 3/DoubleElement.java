import java.util.Arrays;
public class DoubleElement {
    public static void main(String[] args)
    {
        int[] arr = {1,2,3,4,5,6};
        int[] arr2 = {1,2,3,4,5,6};
        
        for(int i = 0; i < arr.length; i++){
            arr[i] *= 2;
        }

        System.out.println("Using For Loop : ");
        System.out.println(Arrays.toString(arr));

        for(int n : arr2){
            n *= 2;
        }

        System.out.println("Using For Each Loop : ");
        System.out.println(Arrays.toString(arr2));
    }
}

//output
// Using For Loop : 
// [2, 4, 6, 8, 10, 12]
// Using For Each Loop : 
// [1, 2, 3, 4, 5, 6]