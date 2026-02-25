// Find the Last Digit of a Number Without using
// % operator.
// Int n=12345;
// Output:
// 5
package OpratorArithemetic;

import java.util.Scanner;

public class Main8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        // int n=12345;
        int last_digit=n-(n/10)*10;
        System.out.println("Last Digit of number is "+ last_digit);
        
    }
}
