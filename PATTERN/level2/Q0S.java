// package PATTERN.level2;

// public class Q0S {
    
// }
package PATTERN.level2;
import java.util.Scanner;

public class Q0S {
    public static void PrintPattern(int n){
       
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                  int row=Math.min(i,n-1-i);
                  int col=Math.min(j,n-1-j);
                  int ans=Math.min(row,col);
                  System.out.print((ans)+" ");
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
// 0 0 0 0 0 0 0 
// 0 1 1 1 1 1 0
// 0 1 2 2 2 1 0
// 0 1 2 3 2 1 0
// 0 1 2 2 2 1 0
// 0 1 1 1 1 1 0
// 0 0 0 0 0 0 0
