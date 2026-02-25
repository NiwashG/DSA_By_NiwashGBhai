package WhileFunctionIII;
import java.util.*;
public class Main18 {
    public static int PrintSumOfDigit(int n,int a){
        int sum=0;
        int rem=0;
        while(n>0){
            rem=n%10;
            if(rem<=a){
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
        System.out.println("Enter the values of n :->  ");
        int a=sc.nextInt();
        System.out.println("Sum Of Digit Even of number:->   "+PrintSumOfDigit(n,a));
    }
}
// Write a java program to take a user input
// and print the sum of each digits of the
// number which are less than or equals to
// 5.
// Input:
// N=42765;
// Output:
// 11