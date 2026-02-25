package PATTERN.Class;

import java.util.Scanner;

public class Maint1 {
    public static void GetPattern(int n){
        int space=0;
        int patternWidth=2*n-1;
        for(int i=1;i<=n;i++){
           for(int j=1;j<=space;j++){
            System.out.print("  ");
           }
           for(int j=1;j<=patternWidth;j++){
            System.out.println("* ");

            space++;
            patternWidth-=2;
           }
           System.out.println();
        }
        
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the vkaue if n=  ");
        int n=sc.nextInt();
        GetPattern(n);
    }
}
