// WAP to print the biggest of three
// numbers.

import java.util.Scanner;

public class Main13 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the 1st number");
        int a=sc.nextInt();
        System.out.println("Enter the 2nd number");
        int b=sc.nextInt();
        System.out.println("Enter the 3rd number");
        int c=sc.nextInt();
        String s=(a>b && a>c)?a+"  a is bigger"
                :(b>a && a>c)?b+"  b is bigger"
                :c+"   c is bigger";
        System.out.println(s);           

    }
}
