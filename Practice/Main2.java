package Practice;

import java.util.Scanner;

public class Main2 {
    public static int ReverseTheNumber(int n){
       int rev=0;
        while (n>0) {
            int lastDigit=n%10;
            rev=rev*10+lastDigit;
            n=n/10;
            
        }
        return rev;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n :->   ");
        int n=sc.nextInt();
        int result=ReverseTheNumber(n);
        System.out.println("Number after reversing :=>   "+result);
    }
}
