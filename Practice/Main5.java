package Practice;

import java.util.Scanner;

public class Main5 {
     public static int GetCountTheDigit(int n){
        int count=0;
         while (n>0) {
            int lastDigit=n%10;
            count++;
            n=n/10; 
        }
        return count;
    }
    public static int GetPow(int n,int b){
        b=GetCountTheDigit(n);
        int pow=1;
        while (b>0) {
            int lastDigit=n%10;
            pow=pow*lastDigit;
            n=n/10;
            b--;
        }
        return pow;
    }
    public static boolean ArmstrongNumber(int n){
        int arm=0;
        while (n>0) {
            int lastDigit=n%10;
             arm=arm+GetPow(lastDigit,GetCountTheDigit(n));
             n=n/10;

        }
       if(arm==n){
        return true;
       }
       else{
        return false;
       }
    } 
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n :->   ");
        int n=sc.nextInt();
        boolean result= ArmstrongNumber(n);
        System.out.println("Number is Armstrong  :=>   "+result);
    }
}
