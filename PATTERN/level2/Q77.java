package PATTERN.level2;

import java.util.Scanner;
// A B C D E F G H  I J K L M N O P Q R S T U V W X Y Z
public class Q77 {
    public static void PrintPattern(int n){
        int PattrenWidth=1;
        int space=n-1;
       
        for(int i=1;i<=n;i++){
              int num=n; 
              for(int j=1;j<=space;j++){
               
                System.out.print("  ");
            }
            int colMid=PattrenWidth/2+1;
            for(int j=1;j<=PattrenWidth;j++){
               if(j<colMid){
                System.out.print(num++ +" ");
               }else{
                System.out.print(num-- +" ");
               }
            }
          
            space--;
            PattrenWidth+=2;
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
// 5
//         5 
//       5 6 5
//     5 6 7 6 5
//   5 6 7 8 7 6 5
// 5 6 7 8 9 8 7 6 5