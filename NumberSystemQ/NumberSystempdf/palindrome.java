package NumberSystemQ.NumberSystempdf;

import java.util.Scanner;

public class palindrome {
    public static boolean palindrome(int n){
        int num=n;
        int rev=0;
        while(n>0){
            int LastDigit=n%10;
            rev=rev*10+LastDigit;
            n=n/10;
        }
        return rev==num;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n for checking the palindrome number!...");
        int n=sc.nextInt();
        if(palindrome(n)){
            System.out.println("This is palindrome number");
        }
        else{
            System.out.println("This is not palindrome number!..................");
        }
    }
}
