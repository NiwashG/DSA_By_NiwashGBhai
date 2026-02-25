package PATTERN.level2;

import java.util.Scanner;
// A65 B66 C67 D68 E69 F G H  I J K L M N O P Q R S T U V W X Y Z
public class Q94 {
    public static void PrintPattern(int n){
        int PattrenWidth=n;
        int space=0;
       
        for(int i=1;i<=n;i++){
            
              for(int j=1;j<=space;j++){
               
                System.out.print("   ");
            }
      
          
            for(int j=1;j<=PattrenWidth;j++){
              System.out.print("*     ");
         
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
// 7
// *     *     *     *     *     *     *     
//    *     *     *     *     *     *
//       *     *     *     *     *
//          *     *     *     *
//             *     *     *
//                *     *
//                   *
