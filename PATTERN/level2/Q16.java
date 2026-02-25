package PATTERN.level2;

import java.util.Scanner;

public class Q16 {
    public static void PrintPattern(int n){
        int PattrenWidth=n-1;
        int space=0;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=space;j++){
                System.out.print("  ");
            }
            for(int j=1;j<=PattrenWidth;j++){
                System.out.print("* ");
            }
            PattrenWidth--;
            space++;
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
