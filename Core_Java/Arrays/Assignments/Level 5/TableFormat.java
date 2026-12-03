public class TableFormat {
    public static void main(String[] args)
    {
        String[][] data = {
            {"Amit", "Mumbai"},
            {"Sara", "Pune"},
            {"John", "Nashik"}
        };

        System.out.printf("%-10s%-10s%n", "Name", "City");
        System.out.println("--------------");
        for(int  i = 0 ;i < data.length; i++){
            for(int j = 0; j < data[i].length; j++){
                System.out.printf("%-10s", data[i][j]);
            }
            System.out.println();
        }
    }
}
