package Practice;

import java.util.Scanner;

public class Main3 {
     public static boolean Palindrome(int n){
        int num=n;
       int rev=0;
        while (n>0) {
            int lastDigit=n%10;
            rev=rev*10+lastDigit;
            n=n/10;
            
        }
       if(rev==num){
        return true;
       }
       else{
        return false;
       }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n :->   ");
        int n=sc.nextInt();
        Boolean result=Palindrome(n);
        System.out.println("Number is palindrome  :=>   "+result);
    }
}
