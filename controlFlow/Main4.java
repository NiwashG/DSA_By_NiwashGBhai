package controlFlow;

import java.util.Scanner;

// WAP to take three angles of a triangle
// from user and print triangle is valid or not
// using if else statement.
public class Main4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the first Angle  ==   ");
        int a=sc.nextInt();
        System.out.println("enter the second Angle  ==   ");
        int b=sc.nextInt();
        System.out.println("enter the third Angle  ==   ");
        int c=sc.nextInt();
        if(a+b+c==180){
          System.out.println("triangle is valid ");
        }else{
            System.out.println("Not triangle is valid ");
        }
    }
}
