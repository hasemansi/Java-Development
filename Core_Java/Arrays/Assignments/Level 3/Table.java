import java.util.*;
public class Table {
    public static void main(String[] args)
    {
        int[] tableArr = new int[10];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to print table: ");
        int n = sc.nextInt();

        for(int i = 0; i < tableArr.length; i++){
            tableArr[i] = n * (i+1);
        }

        System.out.println("Table of :" + n + "\n" + Arrays.toString(tableArr));
    }
}
