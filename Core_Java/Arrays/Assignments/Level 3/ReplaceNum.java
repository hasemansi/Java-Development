import java.util.*;
public class ReplaceNum{
    public static void main(String[] args)
    {
        int[] arr = {1,2,-4,6,-9,-8,5};
        System.out.println("Brfore replacement of negative number : ");
        System.out.println(Arrays.toString(arr));

        for(int i = 0; i < arr.length; i++){
            if(arr[i] < 0){
                arr[i] = 0;
            }
        }

        System.out.println("After replacement of negative number : ");

        System.out.println(Arrays.toString(arr));
    }
}