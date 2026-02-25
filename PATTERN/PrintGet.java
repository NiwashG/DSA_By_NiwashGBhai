package PATTERN;

import java.util.Scanner;

public class  PrintGet {
    public static void PrintPattern(int n){
        int space=n-1;
        int mid=n/2+1;
        int PatternWidth=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=space;j++){
                System.out.print("  ");
            }
            for(int j=1;j<=PatternWidth;j++){
                System.out.print("*   ");
            }
            if(i<mid){
                space--;
                PatternWidth++;
            }
            else{
                space++;
                PatternWidth--;
            }
            System.out.println();
        }

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vleue sof n");
        int n=sc.nextInt();
        PrintPattern(n);
    }
}
