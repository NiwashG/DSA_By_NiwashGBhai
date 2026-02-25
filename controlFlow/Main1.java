package controlFlow;

import java.util.Scanner;
// Q:1
// WAP to print big of two numbers using if
// else statement.
public class Main1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the first number === ");
        int a=sc.nextInt();
        System.out.println("Enter the second number === ");
        int b=sc.nextInt();
        if(a>b){
            System.out.println("First" +a+ " number is bigger");
        }else
        {

            System.out.println("First " +b+ " number is bigger");
        }
        System.out.println("number is equal ");
           

    }
}
