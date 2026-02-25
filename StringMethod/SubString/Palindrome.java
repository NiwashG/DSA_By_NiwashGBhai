package StringMethod.SubString;

import java.util.Scanner;

public class Palindrome {
    public static boolean Palindrome(String s){
        String s1="";
        for(int i=0;i<s.length();i++){
             s1=s.charAt(i)+s1;
        }
        return s.equalsIgnoreCase(s1);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of String for checking the Palidome");
        String s=sc.nextLine();
        if( Palindrome(s)){
            System.out.println("Yes It is palindromic String or number");
        }
        else{
            System.out.println("No It is not palindromic String or number");
        }

    }
}
