

// For a given number int n=5783;
// a. Print the last digit of the number
// b. Print the last two digit of the number
// c. Remove the last digit of the number
// d. Remove the last two digit of the number
package OpratorArithemetic;
public class Main1 {
    public static void main(String[] args) {
        int n=5783;
        System.out.println("Your Last_Digit Number is "+ n%10);
        System.out.println("Your Last_two_Digit Number is "+ n%100);


        System.out.println("Remove Last_Digit Number is "+ n/10);
        System.out.println("Remove Last_two_Digit Number is "+ n/100);
    }
}
