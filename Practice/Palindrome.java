package Practice;

import java.util.Scanner;

public class Palindrome {
    public static void CheckPalindrome(String s){
        int start=0;
        int end=s.length()-1;
        while(start<end){
            if(s.charAt(start)==s.charAt(end)){
                start++;
                end--;
            }
            else{
                System.out.println("No");
                return;
            }
        }
        System.out.println("Yes");
       

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string  ;->   ");
        String s=sc.nextLine();
        CheckPalindrome(s);

    }
}
