// For a given three-digit number int n=578;
// Print each digit of the number one by one from
// Right to Left.
// o/p:
// 8
// 7
// 5

package OpratorArithemetic;

public class Main2 {
    public static void main(String[] args) {
        int n=578;
        // int rem=n%10;
        // System.out.println("Print Number one by one from right to left "+rem);
        // n=n/10;
        // int rem1=n%10;
        // System.out.println("Print Number one by one from right to left "+rem1);
        // n=n/10;
        // int rem2=n%10;
        // System.out.println("Print Number one by one from right to left "+rem2);
        // n=n/10;
        while(n>0){
            int rem=n%10;
            System.out.println("Print one by one number from right to left "+rem);
            n=n/10;
        }







    }
}
