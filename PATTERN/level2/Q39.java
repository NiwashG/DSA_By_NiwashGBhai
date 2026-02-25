package PATTERN.level2;

import java.util.Scanner;

public class Q39 {
    public static void PrintPattern(int n){
        int PattrenWidth=1;
        int space=n-1;
      
        for(int i=1;i<=n;i++){
                int num=n;
              for(int j=1;j<=space;j++){
               
                System.out.print("\t");
            }
            
            for(int j=0;j<PattrenWidth;j++){
               
                System.out.print((num--) +"\t");
            }
            space--;
            PattrenWidth++;
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n!  ");
        int n=sc.nextInt();
        PrintPattern(n);
    }
}




// Enter the values of n!  
// 7
//                                                 7
//                                         7       6  
//                                 7       6       5  
//                         7       6       5       4  
//                 7       6       5       4       3  
//         7       6       5       4       3       2  
// 7       6       5       4       3       2       1  