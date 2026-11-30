import java.util.*;
import java.util.stream.IntStream;
public class StatArray {
    public static void main(String[] args)
    {
        int[] a = {4,9,6,7};

        IntStream s = Arrays.stream(a);
        int total = s.sum();
        System.out.println("Sum :"+total);

        int max = Arrays.stream(a).max().getAsInt();
        System.out.println("Maximum : "+max);

        int min = Arrays.stream(a).min().getAsInt();
        System.out.println("Minimum : "+min);

        double average = Arrays.stream(a).average().getAsDouble();
        System.out.println("Average :"+average);
    }
}
