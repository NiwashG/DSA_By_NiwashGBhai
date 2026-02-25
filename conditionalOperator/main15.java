
// print second largest of three distinct
// numbers using ternary operator only.

import java.util.Scanner;

public class main15 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the 1st number");
        int a=sc.nextInt();
        System.out.println("Enter the 2nd number");
        int b=sc.nextInt();
        System.out.println("Enter the 3rd number");
        int c=sc.nextInt();
        int s=(a>b && a<c)?(b>c?b:c)
                :(b>a && b>c)?(a>c?a:c)
                :(a>b?a:b);
        System.out.println(s);            
    }
}
