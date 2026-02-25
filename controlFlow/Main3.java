package controlFlow;

import java.util.Scanner;

// WAP to take a character input and print it
// is alphabet or not using if else statement.
public class Main3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the character    ");
        char  ch=sc.nextLine().charAt(0);
        if(ch>='A' && ch<='Z' || ch>='a' && ch<='z'){
           System.out.println("Yes it is alphbate");
        }
        else{
            System.out.println("It is nor alphabate");
        }
       
    }
}
