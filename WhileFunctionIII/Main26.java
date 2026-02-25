package WhileFunctionIII;

import java.util.Scanner;

public class Main26 {
    public static boolean StringPalindrome(String str){
         int n=str.length();
         int i=0,j=n-1;
         while (i<=j) {
            if(str.charAt(i)==str.charAt(j)){
                i++;
                j--;   
            }
            else
                return false;  
         }
         return true;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String:->   ");
        String str=sc.nextLine();
        System.out.println(StringPalindrome(str));

      
    }
}

// Write a java program to take a String input and
// check whether the given String is a palindrome
// String or not(Without reversing)
// Palindrome String: if String is same from both side
// Input:
// String s1=“madam”;
// Output:
// madam is a Palindrome String
