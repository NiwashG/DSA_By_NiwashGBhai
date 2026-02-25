// WAP to print the bigger of two numbers.

import java.util.Scanner;

public class Main11 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Please enter the number 1st ");
        int a=sc.nextInt();
        System.out.println("Please enter the number 2nd ");
        int b=sc.nextInt();
        String s=a>b?"a is bigger":"b is bigger";
        System.out.println(s);
    }
}
