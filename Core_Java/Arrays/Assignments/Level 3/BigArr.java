import java.util.Arrays;
public class BigArr {

    public static int[] grow(int[] old, int newSize)
    {
        if(newSize < old.length){
            throw new IllegalArgumentException("new size must be greater than old.length");
        }

        int[] result = new int[newSize];

        for(int i = 0; i<old.length; i++){
            result[i] = old[i];
        }

        return result;
    }
    public static void main(String[] args)
    {
        int[] a = {1,2,3,4};
        a = grow(a,10);
        System.out.println(Arrays.toString(a));
    }
}
