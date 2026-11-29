import java.util.*;
public class ReverseArray {
    public static void main(String[] args) {
        String[] names = {"mansi","shreya","tejas","ashish"};
        Arrays.sort(names);
        System.out.println(Arrays.toString(names));
        Arrays.sort(names,Collections.reverseOrder());
        System.out.println(Arrays.toString(names));
    }
}
