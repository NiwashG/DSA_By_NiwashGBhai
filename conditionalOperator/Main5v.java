// WAP to check whether the three sides of
// a triangle is valid or not.

import java.util.Scanner;

public class Main5v {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter  the values of x=  ");
        int x=sc.nextInt();
        System.out.println("Enter the values of y = ");
        int y=sc.nextInt();
        System.out.println("Enter the values of y = ");
        int z=sc.nextInt();
        String s=x+y>z?"Valid Triangle":"Not a valid Tringle";
        System.out.println(s);
    }
}
