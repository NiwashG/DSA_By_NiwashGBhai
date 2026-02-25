package PATTERN.level2;

import java.util.Scanner;
// A65 B66 C67 D68 E69 F G H  I J K L M N O P Q R S T U V W X Y Z
public class Q114 {
    public static void PrintPattern(int n){
        int PattrenWidth=n*2-1;
        int space=0;
       int num=n;
        for(int i=1;i<=n;i++){
             
            for(int j=1;j<=space;j++){
               
                System.out.printf("    ");
            }
      
          
            for(int j=1;j<=PattrenWidth;j++){
              System.out.printf("%4d",(num));
         
            }
            num--;
            space++;
            PattrenWidth-=2;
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
//    5   5   5   5   5   5   5   5   5
//        4   4   4   4   4   4   4
//            3   3   3   3   3
//                2   2   2
//                    1
