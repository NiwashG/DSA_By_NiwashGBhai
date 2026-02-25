package Arrays430cCLass;

import java.util.Scanner;

public class Q42StoreFirstNPalindromeInArrays {
    public static boolean isPalindrome(int n){
        int rev=0;
        int num=n;
        while (n>0) {
           int lastDigit=n%10;
           rev=rev*10+lastDigit;
           n=n/10; 
        }
        return num==rev;
    }
     public static int [] Q42StoreFirstNPalindromeInArrays1(int n){
        int [] Palindrome=new int[n];
        int i=0;
        for(int num=1;;num++){
            if(isPalindrome(num)){
                Palindrome[i]=num;
                i++;
                if(i==n){
                    return Palindrome;
                }
            }
        }
      

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n for range of finding palindromic number is ");
        int n=sc.nextInt();

        int [] a=Q42StoreFirstNPalindromeInArrays1(n);
         for(int i:a){
            System.out.print(i+" ");
        }

    }
}
