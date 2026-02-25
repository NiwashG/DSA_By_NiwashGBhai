// WAP to print the smallest of three
// numbers.

import java.util.Scanner;

public class main14 {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.println("Enter the 1st number");
        int a=sc.nextInt();
        System.out.println("Enter the 2nd number");
        int b=sc.nextInt();
        System.out.println("Enter the 3rd number");
        int c=sc.nextInt();
        String s=(a<b && a<c)?a+"  a is smaller"
                :(b<a && a<c)?b+"  b is smaller"
                :c+"   c is smaller";
        System.out.println(s);           
    }
}
