import java.util.Arrays;
public class FillArray {
    public static void main(String[] args)
    {
        int[] a = new int[5];

        Arrays.fill(a,6);
        System.out.println(Arrays.toString(a));

        Arrays.fill(a,2,4,9);
        System.out.println(Arrays.toString(a));
    }
}
