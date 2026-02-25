// WAP to check and print the given +ve  number is a three digit number or not.

import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Eneter the vlues of n  = ");
        int n=sc.nextInt();
        String r=n>=100 && n<=999?"Number is 3 digit":"Number is not 3 digit";
        System.out.println(r);
    }
}
