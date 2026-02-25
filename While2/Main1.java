package While2;

import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter the vlues of n:-> "); 
       int n=sc.nextInt();
       System.out.println("Enter the vlues of i:-> ");
       int i=sc.nextInt();
       int sum=0;
    //    while (i<=n) {
    //     sum=sum+i;
    //     i++;
    //    }
    //    System.out.println(sum);
    int res=n*(n+1)/2;
    System.out.println(res);
    }
}




// WAJP to print sum of all natural numbers from 1 to 100.

// 1+2+3+4+………+100

