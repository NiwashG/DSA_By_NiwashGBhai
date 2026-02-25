package PATTERN.level2;

import java.util.Scanner;
// A65 B66 C67 D68 E69 F G H  I J K L M N O P Q R S T U V W X Y Z
public class Q95 {
    public static void PrintPattern(int n){
        int PattrenWidth=n;
        int space=0;
        int num=1;
        for(int i=1;i<=n;i++){
            
              for(int j=1;j<=space;j++){
               
                System.out.print("   ");
            }
      
          
            for(int j=1;j<=PattrenWidth;j++){
              System.out.print(num+"     ");
         
            }
            num++;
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
// 1     1     1     1     1     1     1     
//    2     2     2     2     2     2
//       3     3     3     3     3
//          4     4     4     4
//             5     5     5
//                6     6
//                   7
