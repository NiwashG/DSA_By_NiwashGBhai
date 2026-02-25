// WAP to print the smaller of two numbers.

import java.util.Scanner;

public class Main12 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of 1st number");
        int a=sc.nextInt();
         System.out.println("Enter the vlues of 2nd number");
        int b=sc.nextInt();
        String s=a<b?a+"   a is smaller":b+"  b is smaller";
        System.out.println(s);

    }
}
