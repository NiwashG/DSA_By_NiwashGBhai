package PATTERN.level2;

import java.util.Scanner;
// A65 B66 C67 D68 E69 F G H  I J K L M N O P Q R S T U V W X Y Z
public class Q104 {
    public static void PrintPattern(int n){
        int PattrenWidth=n;
        int space=0;
        int num=n*(n+1)/2+64;
        for(int i=1;i<=n;i++){
           
            for(int j=1;j<=space;j++){
               
                System.out.print("   ");
            }
      
          
            for(int j=1;j<=PattrenWidth;j++){
              System.out.print((char)num-- +"     ");
         
            }
       
            space++;
            PattrenWidth--;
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
// 9
// m     l     k     j     i     h     g     f     e     
//    d     c     b     a     `     _     ^     ]
//       \     [     Z     Y     X     W     V
//          U     T     S     R     Q     P
//             O     N     M     L     K
//                J     I     H     G
//                   F     E     D
//                      C     B     
//                         A


// Enter the values of n!  
// 5
// O     N     M     L     K
//    J     I     H     G
//       F     E     D
//          C     B
//             A