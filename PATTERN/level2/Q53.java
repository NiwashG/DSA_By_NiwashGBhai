package PATTERN.level2;

import java.util.Scanner;
// A B C D E F G H  I J K L M N O P Q R S T U V W X Y Z
public class Q53 {
    public static void PrintPattern(int n){
        int PattrenWidth=1;
        int space=n-1;
        
        for(int i=1;i<=n;i++){
              
              for(int j=1;j<=space;j++){
               
                System.out.print("  ");
            }
            
            for(int j=0;j<PattrenWidth;j++){
               
                System.out.print( i%2+"   ");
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
//             1   
//           0   0
//         1   1   1
//       0   0   0   0
//     1   1   1   1   1
//   0   0   0   0   0   0
// 1   1   1   1   1   1   1
