// For a given three-digit number int n=578;
// Print each digit of the number one by one from
// Left to Right.
// o/p:
// 5
// 7
// 8
package OpratorArithemetic;

public class Main3 {
    public static void main(String[] args) {
        int n=578897897;
        int digit=(n+"").length();
        // System.out.println("print  first Number of Digit "+n/100);
        // n=n%100;
        // System.out.println(n);

        // // System.out.println("Second Number of Digit "+n/10);
        // // n=n%10;

        // System.out.println("Second Number of Digit "+n/1);
        //  n=n%1;



        while (n>0) {
           System.out.println("Print First digit number of "+((n/(int)Math.pow(10, digit-1))%10));
           digit--;
        }
    }
}
