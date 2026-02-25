
package PATTERN.level2;

import java.util.Scanner;

public class Main67 {
    public static void GetPattern(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print("  ");
            }
            for(int j=1;j<=2*i-1;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of n ");
        int n=sc.nextInt();
        GetPattern(n);

    }

}
