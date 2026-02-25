package PATTERN.level2;

import java.util.Scanner;

public class Qnew {
    public static void PrintPattern(int n){
        int max=n/2+1;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                  int row=Math.min(i,n-1-i);
                  int col=Math.min(j,n-1-j);
                  int ans=Math.min(row,col);
                  System.out.print((max-ans)+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n ");
        int n=sc.nextInt();
        // int n=7;
        PrintPattern(n);
    }
}



// Enter the values of n 
// 7
// 4 4 4 4 4 4 4 
// 4 3 3 3 3 3 4
// 4 3 2 2 2 3 4
// 4 3 2 1 2 3 4
// 4 3 2 2 2 3 4
// 4 3 3 3 3 3 4
// 4 4 4 4 4 4 4
