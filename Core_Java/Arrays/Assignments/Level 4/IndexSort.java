import java.util.*;
public class IndexSort{
    public static void main(String[] args)
    {
        int[] a = {1,4,3,5,7,3,8,9};
        Arrays.sort(a,2,5);
        System.out.println(Arrays.toString(a));
    }
}