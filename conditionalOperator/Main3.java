// WAP to check and print the given number
// is divisible by both 3 and 5 or only by 3,
// only by 5 or None.

import java.util.Scanner;

public class Main3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of n  =  ");
        int n=sc.nextInt();
        String s=n%3==0 && n%5==0 ?"number is divisible by 3 and 5":
                 n%3==0?"number is divisible by 3":
                 n%5==0?"Number is divible by 5"
                 :"Number is not divible by any number";
        System.out.println(s);
    }
}
