import java.util.*;

public class Fibonacci{
    public static void main(String[] args)
    {
        int n = 10;
        int[] fbArr = new int[n];
        fbArr[0] = 0;
        fbArr[1] = 1;

        for(int i = 2; i<n; i++){
            fbArr[i] = (fbArr[i-1]) + (fbArr[i-2]);
        }
        System.out.println(Arrays.toString(fbArr));
    }
}