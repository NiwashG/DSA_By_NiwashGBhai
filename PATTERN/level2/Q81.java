package PATTERN.level2;

import java.util.Scanner;
// A B C D E F G H  I J K L M N O P Q R S T U V W X Y Z
public class Q81 {
    public static void PrintPattern(int n){
        int PattrenWidth=1;
        int space=n-1;
         int num=1; 
        for(int i=1;i<=n;i++){
             
              for(int j=1;j<=space;j++){
               
                System.out.print("  ");
            }
            int colMid=PattrenWidth/2+1;
            for(int j=1;j<=PattrenWidth;j++){
               if(j<colMid){
                System.out.printf(num++ +" ");
               }else{
                System.out.print(num-- +" ");
               }
            }
            num+=2;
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
//         1 
//       2 3 2
//     3 4 5 4 3
//   4 5 6 7 6 5 4
// 5 6 7 8 9 8 7 6 5