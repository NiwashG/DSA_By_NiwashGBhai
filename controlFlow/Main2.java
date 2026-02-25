package controlFlow;

import java.util.Scanner;

// WAP to print all are equal if all have same
// value or print biggest value of three
// numbers using if else statement.
public class Main2 {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.println("Enter the first number === ");
        int a=sc.nextInt();
        System.out.println("Enter the second number === ");
        int b=sc.nextInt();
        System.out.println("Enter the Third number === ");
        int c=sc.nextInt();
        if(a==b && b==c){
            System.out.println("All  number is equals");
        }else if (a>b && b>c) {
            System.out.println("First" +a+ " number is bigger");
        }else if(b>c){
            System.out.println("second " +b+ " number is bigger");
        }else{
            System.out.println("third is greater"+c);
        }
    }
}
