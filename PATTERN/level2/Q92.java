package PATTERN.level2;

import java.util.Scanner;
// A65 B66 C67 D68 E69 F G H  I J K L M N O P Q R S T U V W X Y Z
public class Q92 {
    public static void PrintPattern(int n){
        int PattrenWidth=1;
        int space=n-1;
        int num=65;
        for(int i=1;i<=n;i++){
             
              for(int j=1;j<=space;j++){
               
                System.out.printf("    ");
            }
            
            int colMid=PattrenWidth/2+1;
            for(int j=1;j<=PattrenWidth;j++){
               if (j<colMid) {
                System.out.printf("%4s",(char)num++);
               }
               else{
                System.out.printf("%4s",(char)num--);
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
//                    A
//                B   C   B
//            C   D   E   D   C
//        D   E   F   G   F   E   D
//    E   F   G   H   I   H   G   F   E