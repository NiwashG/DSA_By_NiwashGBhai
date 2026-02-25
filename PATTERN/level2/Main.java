package PATTERN.level2;

import java.util.Scanner;

public class Main {
    public static void GetPattern(int n){
        int count=n*(n+1)/2;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print((count-(i-j))+" ");
               
            }
            count=count-i;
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

