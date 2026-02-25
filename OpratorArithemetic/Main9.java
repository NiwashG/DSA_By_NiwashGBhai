// Find the fisrt Digit of a Number Without using
// % operator.
// Int n=12345;
// Output:
// 5
package OpratorArithemetic;

import java.util.Scanner;

public class Main9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        // int n=699;
        // System.out.println(n/100);
        int Count_digit=(n+"").length();
        System.out.println(Count_digit);
        System.out.println("Print first digit of number "+ n/((int)Math.pow(10, Count_digit-1)));
    }
}
