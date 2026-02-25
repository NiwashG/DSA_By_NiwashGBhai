package PATTERN.level2;

import java.util.Scanner;

public class Q24 {
    public static void PrintPattern(int n){
        int PattrenWidth=1;
       int num=n*(n/2+1);
        for(int i=1;i<=n;i++){
             
            for(int j=1;j<=PattrenWidth;j++){
                System.out.print(num-- +"\t");
            }
            
            PattrenWidth++;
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
// 15
// 14      13
// 12      11      10
// 9       8       7       6
// 5       4       3       2       1
