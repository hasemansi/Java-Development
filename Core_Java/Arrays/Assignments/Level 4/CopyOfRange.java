import java.util.Arrays;
public class CopyOfRange {
    public static void main(String[] args)
    {
        int[] x = {1,2,3,4,5,6,7,8,9};
        System.out.println(Arrays.toString(x));

        int[] y = Arrays.copyOfRange(x,2,6);
        System.out.println(Arrays.toString(y));
    }
}
