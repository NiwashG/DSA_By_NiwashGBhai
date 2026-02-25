package NumberSystemQ.NumberSystempdf;

import java.util.Scanner;

public class p13rintCountAllPalAndAlsoPrime {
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
    public static boolean IsPrimeNumberOrNot(int n){
        if(n<1){
            return false;
        }
        else if(n==2 || n==3){
            return true;
        }
        else if(n%2==0){
            return false;
        }
        for(int i=3;i*i<=n;i+=2){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of starting for checking the palindrome number!...");
        int start=sc.nextInt();
        System.out.println("Enter the values of ending  for checking the palindrome number!...");
        int end=sc.nextInt();
        
        int count=0;
        for(int i=start;i<=end;i++){
            if(palindrome(i)){
                if(i>1){
                   if(IsPrimeNumberOrNot(i)){
                   System.out.print(i+" ");
                   count++;
                } 
            }        
            }
        }
        System.out.println("\nTotal Number of palidromic :"+count);
    }
}
