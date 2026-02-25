package while1.oldwhile;

import java.util.Scanner;

public class Main13 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the nth term of fibonacci Serires:->   ");
        int n=sc.nextInt();
        int a=0;
        int b=1;
        int i=0;
        while (i<n) {
            int c=a+b;
            a=b;
            b=c;
            i++;
            
        }
        System.out.println(a);
    }
}
// WAJP to print the nth term of Fibonacci series.
// i/p: 7
// o/p: 13

