package PATTERN.level2;

import java.util.Scanner;

public class Pattern1 {
    public static void PrintPattern(int n){
        int space=n-1;
        int patterWidth=1;
        
        for(int i=1;i<=n;i++){
            int num=1;
            for(int j=1;j<=space;j++){
                System.out.print("  ");
            }
            int mid=patterWidth/2+1;
            for(int j=1;j<=patterWidth;j++){
                if(j<mid){
                    System.out.print(num++ +" ");
                }else{
                    System.out.print(num-- +" ");
                }
            }
            space--;
            patterWidth+=2;
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter thevlues of n!   ");
        int n=sc.nextInt();
        PrintPattern(n);
    }
}
