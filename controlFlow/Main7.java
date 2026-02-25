package controlFlow;

import java.util.Scanner;

// WAP to check the given year is a Leap
// year or NOT.
public class Main7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the year for checking leap year");
        int year=sc.nextInt();
        if(year%4==0 && year%100!=0 || year%400==0){
            System.out.println("leap year");
        }else{
            System.out.println("Not a leap");
        }
    }
}
