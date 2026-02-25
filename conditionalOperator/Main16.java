

// WAJP to print the biggest of four
// numbers.
import java.util.Scanner;

public class Main16 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the 1st number");
        int a=sc.nextInt();
        System.out.println("Enter the 2nd number");
        int b=sc.nextInt();
        System.out.println("Enter the 3rd number");
        int c=sc.nextInt();
        System.out.println("Enter the 4th number");
        int d=sc.nextInt();
        String s=(a>b && a>c && a>d)?a+" a is bigger"
                 :(b>a && b>c && b>d)?b+" b is bigger"
                 :(c>a && c>b && c>d)?c+"  c is bigger"
                 :d+"  d is bigger";
        System.out.println(s);         
    }
}
