package PATTERN.level2;

import java.util.Scanner;
// A B C D E F G H  I J K L M N O P Q R S T U V W X Y Z
public class Q82 {
    public static void PrintPattern(int n){
        int PattrenWidth=1;
        int space=n-1;
         int num=1; 
        for(int i=1;i<=n;i++){
             
              for(int j=1;j<=space;j++){
               
                System.out.print("\t\t");
            }
            int colMid=PattrenWidth/2+1;
            for(int j=1;j<=PattrenWidth;j++){
               if(j<colMid){
                System.out.printf(num++ +"\t\t");
               }else{
                System.out.print(num-- +"\t\t");
               }
            }
            num+=i+1;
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
//                                                                 1
//                                                 2               3               2
//                                 4               5               6               5               4
//                 7               8               9               10              9               8               7
// 11              12              13              14              15              14              13              12              11