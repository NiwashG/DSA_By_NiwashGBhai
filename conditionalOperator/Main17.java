import java.util.Scanner;
// WAJP to print the smallest of four
// numbers.
public class Main17 {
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
        String s=(a<b && a<c && a<d)?a+" a is smaller"
                 :(b<a && b<c && b<d)?b+" b is smaller"
                 :(c<a && c<b && c<d)?c+"  c is smaler"
                 :d+"  d is smaller";
        System.out.println(s); 
    }
}
