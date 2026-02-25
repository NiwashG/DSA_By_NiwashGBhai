package PATTERN.level2;

import java.util.Scanner;
// A B C D E F G H  I J K L M N O P Q R S T U V W X Y Z
public class Q87 {
    public static void PrintPattern(int n){
        int PattrenWidth=1;
        int space=n-1;
        char num='A'; 
        for(int i=1;i<=n;i++){
             
              for(int j=1;j<=space;j++){
               
                System.out.printf("    ");
            }
      
           
            for(int j=1;j<=PattrenWidth;j++){
               System.out.printf("%4s",num);
         
            }
            num++;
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
//                    A
//                B   B   B
//            C   C   C   C   C
//        D   D   D   D   D   D   D
//    E   E   E   E   E   E   E   E   E