package WhileFunctionIII;
import java.util.*;
public class Main16 {
    public static int PrintSumOfEvenDigit(int n){
        int sum=0;
        int rem=0;
        while(n>0){
            rem=n%10;
            if(rem%2==0){
               sum+=rem;
            }
            n=n/10;
        }  
        return sum  ;   
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n :->  ");
        int n=sc.nextInt();
        System.out.println("Sum Of Digit Even of number:->   "+PrintSumOfEvenDigit(n));
    }
}
// Write a java program to take a user input
// and print the sum of each even digits of
// the number.
// Input:
// N=42765;
// Output:
// 12
