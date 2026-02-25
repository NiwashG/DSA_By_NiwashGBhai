package PATTERN.Class;

import java.util.Scanner;

public class Pattern43 {
    public static void PrintPattern(int n){
        int space=n-1;
        int PatternWidth=1;
        int num=n*(n+1)/2;
        for(int i=1;i<=n;i++){
            // int num=PatternWidth;
            for(int j=1;j<=space;j++){
                System.out.print("\t");
            }
            for(int j=1;j<=PatternWidth;j++){
                System.out.print(num++ +"\t");
            }
            num=num-(2*i+1);
            space--;
            PatternWidth++;
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of n    ");
        int n=sc.nextInt();
        PrintPattern(n);
    }
}


