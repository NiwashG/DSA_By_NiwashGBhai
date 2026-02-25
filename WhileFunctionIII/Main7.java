package WhileFunctionIII;
import java.util.*;
public class Main7 {
    public static int GetCountDigit(int n){
        int rem=0;
        int count=0;
        int max=Integer.MIN_VALUE;
        while(n>0){
            rem=n%10;
            n=n/10;
            count++;
        }
        return count;  
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n :->  ");
        int n=sc.nextInt();
        int result=GetCountDigit(n);
        System.out.println("Count Digit of number :->  "+result);
    }
}

// Write a java program to take a user input
// and count the total digit of the number.
// Input:
// N=43705;
// Output:
// 5
