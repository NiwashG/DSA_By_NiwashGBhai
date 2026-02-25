package While2;

import java.util.Scanner;

public class Main20 {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in) ;
       System.out.println("Enter the vlues of n:-> "); 
       int n=sc.nextInt();
       System.out.println("Enter the vlues of i:-> ");
       int i=sc.nextInt();
       int sum=0;
       int res=1;
       while (i>0) {
           res*=n;
           i--;
       }
       System.out.println(res);

    }
}
// WAJP to accept two numbers from user and print power of a to b.
// i/p: 6	3
// o/p: 6 to power 3 is: 216

