import java.util.*;
public class ArrayEquals {
    public static void main(String[] args)
    {
        int[][] a = new int[3][3];
        for(int[] row :a){
            Arrays.fill(row,4);
        }
        
        int[][] b = new int[3][3];
        for(int[] row :b){
            Arrays.fill(row,4);
        }
        
        System.out.println(Arrays.equals(a,b)); // false
        System.out.println(Arrays.deepEquals(a,b)); //true
    }
}
