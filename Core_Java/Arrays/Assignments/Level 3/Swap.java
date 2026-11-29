import java.util.Arrays;
public class Swap {
    public static void main(String[] args)
    {
        int[] arr = {1,2,3,4,5,6};
        int n = arr.length - 1;

        int temp = arr[0];
        arr[0] = arr[n];
        arr[n] = temp;

        System.out.println(Arrays.toString(arr));
    }
}