package WhileFunctionIII;
import java.util.*;
public class Main15 {
    public static int PrintSumOfDigit(int n){
        int sum=0;
        int rem=0;
        while(n>0){
            rem=n%10;
            sum+=rem;
            n=n/10;
        }  
        return sum  ;   
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n :->  ");
        int n=sc.nextInt();
        System.out.println("Sum Of Digit of number:->   "+PrintSumOfDigit(n));
    }
}
// Write a java program to take a user input
// and print the sum of each digit of the
// number.
// Input:
// N=4207065;
// Output:
// 24
