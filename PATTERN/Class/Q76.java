package PATTERN.Class;

import java.util.Scanner;

public class Q76 {
    public static void PrintPattern(int n){
        int space=n-1;
        int PattrenWidth=1;
        int num=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=space;j++){
                System.out.println("  ");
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
        System.out.println("Enter the vlaues of n    ");
        int n=sc.nextInt();
        PrintPattern(n);


    }
    

}
