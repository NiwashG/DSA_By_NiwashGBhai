package PATTERN.Class;

import java.util.Scanner;

public class PrintPattern {
    public static void PrintPattern(int n){
        int patternWidth=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=patternWidth;j++){
                System.out.print("* ");
            }
            patternWidth++;
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of n:-  ");
        int n=sc.nextInt();
        PrintPattern(n);
        
        
    }
}
