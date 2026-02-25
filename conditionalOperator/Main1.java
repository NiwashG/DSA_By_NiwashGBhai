
// WAP to check and print the given number is an
// even number or not.

import java.util.Scanner;

public class Main1{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n  =");
        int n=sc.nextInt();
        String r=n%2==0?"Number is Even":"Number is odd";
        System.out.println(r);
    }
}
