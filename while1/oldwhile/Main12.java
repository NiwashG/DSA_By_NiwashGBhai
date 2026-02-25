package while1.oldwhile;
import java.util.Scanner;
public class Main12 {
        public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of n:->  ");
        int n=sc.nextInt();
        int a=0;
        int b=1;
        int i=0;
        while (i<=n) {
            System.out.print(a+" ");
            int c=a+b;
            a=b;
            b=c;
            i++;
           
        }
        }
}
// WAJP to print all the terms of Fibonacci series up to n.
// i/p: 7
// o/p: 0	1	1	2	3	5	8	13