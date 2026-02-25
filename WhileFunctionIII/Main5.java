package WhileFunctionIII;
import java.util.*;
public class Main5 {
    public static int PrintLargestNumber(int n){
        int rem=0;
        int max=Integer.MIN_VALUE;
        while(n>0){
            rem=n%10;
            if(max<=rem){
                max=rem;
        
            }
            n=n/10;
        }
        return max;  
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n :->  ");
        int n=sc.nextInt();
        int result=PrintLargestNumber(n);
        System.out.println("Largest Number:->  "+result);
    }
}
// Write a java program to take a user input
// and print the biggest digit of the number.
// Input:
// N=43705;
// Output:
// 7
