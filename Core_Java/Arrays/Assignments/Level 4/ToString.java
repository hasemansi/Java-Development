import java.util.*;
public class ToString {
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
        
        System.out.println(Arrays.toString(a)); // false
        System.out.println(Arrays.deepToString(b)); //true
    }
}
