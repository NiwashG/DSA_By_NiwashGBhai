package NumberSystemQ.NumberSystempdf;

import java.util.Scanner;

public class strongNumberInRange {
    public static Boolean isStrong(int n){
        int sum=0;
        int num=n;
        while (n>0) {
            int LastDigit=n%10;
            sum+=factorial(LastDigit) ;
            n=n/10;
        }
        return sum==num;

    }
   
    public static int factorial(int n){
        if(n==0 || n==1){
            return n;
        }
        return n*factorial(n-1);

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Starting values of Range   ");
        int start=sc.nextInt();
        System.out.println("Enter the ending values of Range   ");
        int end=sc.nextInt();
        int count=0;
        for(int i=start;i<=end;i++){
            if(isStrong(i)){
               count++;
               System.out.print(i+" ");
            }
        }
        System.out.println("\nTotal number of Strong Number in given Range.:"+count);
    }
}
