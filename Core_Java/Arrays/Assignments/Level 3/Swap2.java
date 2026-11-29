import java.util.*;
public class Swap2 {
    public static void main(String[] args)
    {
        int[] a = {1,2,3,4,5};
        int[] b = {6,7,8,9,0};

        if(a.length == b.length){
            for(int i = 0;i < a.length ; i++){
                int temp = a[i];
                a[i] = b[i];
                b[i] = temp;
            }
            System.out.println(Arrays.toString(a));
            System.out.println(Arrays.toString(b));
        }
        else {
            System.out.println("Arrays must be the same length.");
        }
    }
}
