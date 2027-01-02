public class PracticeQ {
    public static void main(String[] args){
        //1.print square pattern
        // * * * *
        // * * * *
        // * * * *
        // * * * *
        // * * * *

        // for(int i = 1; i <= 4; i++){
        //     for(int j = 1; j <= 4; j++){
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }


        //2. Print perpendicular lines
        // for(int i = 1; i <= 5; i++){
        //     for(int j = 1; j <= 5; j++){
        //         if(i == 1){
        //             System.out.print("* ");
        //         }
        //         else if(j == 3){
        //             System.out.print("* ");
        //         }
        //         else{
        //             System.out.print("  ");
        //         }
        //     }
        //     System.out.println();
        // }

        //3. Print Right triangle pattern
        // *                                                                                                                                             
        // * *                                                                                                                                           
        // * * *                                                  
        // * * * * 
        // * * * * *

        // for(int i = 1; i <= 5; i++){
        //     for(int j = 1 ; j <= i; j++){
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }

        //4. Print Reverse Right triangle pattern
        // * * * * *                                                                                                                                     
        // * * * *                                                                                                                                       
        // * * *                                                  
        // * * 
        // *

        // for(int i = 1; i <= 5; i++){
        //     for(int j = i ; j <= 5; j++){
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }

        //5.print number square pattern
        // 1111
        // 2222
        // 3333
        // 4444
        // for(int i = 1; i < 5; i++){
        //     for(int j = 1; j < 5; j++){
        //         System.out.print(i);
        //     }
        //     System.out.println();
        // }

        //print increasing number traingle
        // for(int i = 1; i <= 5; i++){
        //     for(int j = 1; j <= i; j++){
        //        System.out.print(j+" ");
        //     }
        //     System.out.println();
        // }

        //print continuous number traingle
        // int num = 1;
        // for(int i = 1; i <= 4; i++){
        //     for(int j = 1; j <= i; j++){
        //        System.out.print(num+ " ");
        //        num++;
        //     }
        //     System.out.println();
        // }

        //print pyramid pattern
        // int rows = 5;
        // for(int i = 0; i <= rows; i++){
        //     for(int j = 1; j <= rows-i; j++){
        //         System.out.print(" ");
        //     }

        //     for(int k = 1; k <= i; k++){
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }

        //print inverted pyramid
        int rows = 5;
        for(int i = 0; i <= rows; i++){
            for(int j = 1; j <= rows-i; j++){
                System.out.print(" ");
            }

            for(int k = 1; k <= i; k++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
