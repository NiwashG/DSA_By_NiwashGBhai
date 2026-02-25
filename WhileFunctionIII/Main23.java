// Write a java program to take a user input and
// print whether the number is a palindrome
// number or not.
// Palindrome Number: if number and its reverse is same then it
// is called palindrome number.
// Input:
// N=34843
// Output:
// 34843 is a Palindrome Numberpackage WhileFunctionIII;
package WhileFunctionIII;
import java.util.*;
public class Main23 {
    public static void  PrintPalindromeNumber(int n){
        int rev=0;
        int number=n;
        while(n>0){
           int  rem=n%10;
            rev=rev*10+rem;
            n=n/10;
        } 
        if(number==rev){
            System.out.println("Number is Palindrome " +number);
        }  
        else{
            System.out.println("Number is not a palindorm+  "+number);
        }    
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n :->  ");
        int n=sc.nextInt();
        PrintPalindromeNumber(n);
       
    }
}