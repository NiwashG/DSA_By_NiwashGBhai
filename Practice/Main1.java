package Practice;

import java.util.Scanner;

public class Main1 {
    public static int GetCountTheDigit(int n){
        int count=0;
        while (n>0) {
            int lastDigit=n%10;
            count++;
            n=n/10;
            
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n :->   ");
        int n=sc.nextInt();
        int result=GetCountTheDigit(n);
        System.out.println("Number of digit :=>   "+result);
    }
}
