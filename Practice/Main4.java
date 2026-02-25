package Practice;

import java.util.Scanner;

public class Main4 {
    public static int GetCountTheDigit(int n){
        int count=0;
         while (n>0) {
            int lastDigit=n%10;
            count++;
            n=n/10; 
        }
        return count;
    }
    public static boolean ArmstrongNumber(int n){
       int indx=GetCountTheDigit(n);
       int num=n;
       int arm=0;
       while (n>0) {
        int lastDigit=n%10;
        arm=arm+(int)Math.pow(lastDigit,indx);
        n=n/10;
       }
       if(arm==num){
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
