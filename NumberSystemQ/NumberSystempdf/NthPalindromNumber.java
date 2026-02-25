package NumberSystemQ.NumberSystempdf;

import java.util.Scanner;

public class NthPalindromNumber {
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
        System.out.println("Enter the values of k values ");
        int k=sc.nextInt();
        int count=0;
        for(int i=1;;i++){
            if(palindrome(i)){
               count++;
               if(count==k){
                 System.out.println("Nth Palindromic Number is :"+i);
               }
            }
        }
       

    }
}
