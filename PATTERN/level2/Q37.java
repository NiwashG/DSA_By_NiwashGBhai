package PATTERN.level2;

import java.util.Scanner;

public class Q37 {
    public static void PrintPattern(int n){
        int PattrenWidth=1;
        int space=n-1;
        int num=1;
        for(int i=1;i<=n;i++){
          
              for(int j=1;j<=space;j++){
               
                System.out.print("\t");
            }
            
            for(int j=0;j<PattrenWidth;j++){
               
                System.out.print((num++) +"\t");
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
//                                                 1
//                                         2       3
//                                 4       5       6
//                         7       8       9       10
//                 11      12      13      14      15
//         16      17      18      19      20      21
// 22      23      24      25      26      27      28