package WhileFunctionIII;
import java.util.*;
public class Main10 {
    public static int PrintEvenDigitOfNumber(int n){
        int rem=0;
        int count=0;
        while(n>0){
            rem=n%10;
            if(rem%2==0){
                count++;
            }
            n=n/10;
        } 
        return count; 
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n :->  ");
        int n=sc.nextInt();
        int result=PrintEvenDigitOfNumber(n);
        System.out.println("Even Digit  of number :-> "+result);
        
    }
}
// Write a java program to take a user input
// and count the even digits of the number.
// Input:
// N=42765;
// Output:
// 3
