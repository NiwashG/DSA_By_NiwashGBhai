// For given numbers x and y. check whether
// y is a factor of x or not.

// Input: x=12, y=4

// Output: y is a factor of y

// Input: x=28, y=5

// Output: y is not a factor of y

import java.util.Scanner;

public class Main4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter  the values of x=  ");
        int x=sc.nextInt();
        System.out.println("Enter the values of y = ");
        int y=sc.nextInt();

        String s=x%y==0?"Y is factor of x":"Y is not a factor";
        System.out.println(s);
    }
}
