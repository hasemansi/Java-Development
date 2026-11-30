import java.util.Arrays;
public class BinarySearch {
    public static void main(String[] args)
    {
        int[] a = {1,6,3,8,7,6,7,2,4};
        int index = Arrays.binarySearch(a,7);
        System.out.println("Index : "+index);

        Arrays.sort(a);
        System.out.println(Arrays.toString(a));
        int index1 = Arrays.binarySearch(a,7);
        System.out.println("Index : "+index1);
    }
}
