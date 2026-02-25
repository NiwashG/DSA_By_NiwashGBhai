package NumberSystemQ.NumberSystempdf;

import java.util.Scanner;

public class printAndCountAllPalindrome {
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
        System.out.println("Enter the values of starting values ");
        int start=sc.nextInt();
        System.out.println("Enter the values of ending values ");
        int end=sc.nextInt();
        int count=0;
        for(int i=start;i<=end;i++){
            if(palindrome(i)){
                System.out.print(i+" ");
                count++;
            }
        }
        System.out.println("\nTotal Number of palindrome number is "+count);

    }
}
