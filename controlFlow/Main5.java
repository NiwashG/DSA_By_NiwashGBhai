package controlFlow;

import java.util.Scanner;

// WAP to take three sides of a triangle and
// print it is a valid triangle or not using if
// else statement.
public class Main5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the first side === ");
        int a=sc.nextInt();
        System.out.println("Enter the second side === ");
        int b=sc.nextInt();
        System.out.println("Enter the Third side === ");
        int c=sc.nextInt();
        if(a<=0 || b<=0 || c<=0){
            System.out.println("invlaid Triangle size issues  !  ");
        }
        if(a+b>c && a+c>b && b+c>a){
            System.out.println("it is a valid triangle");
        }
        else{
            System.out.println("it is not  a valid triangle");
        }
    }
}
