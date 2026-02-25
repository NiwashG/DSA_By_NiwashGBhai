package WhileFunctionIII;
import java.util.*;
public class Main6 {
    public static int PrintLargestDigit(int n){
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

    public static int PrinSmallestDigit(int n){
        int rem=0;
        int min=Integer.MAX_VALUE;
        while(n>0){
            rem=n%10;
            if(min>=rem){
                min=rem;
        
            }
            n=n/10;
        }
        return min;  
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n :->  ");
        int n=sc.nextInt();
        // int result=PrintLargestDigit(n);
        // int result1=PrinSmallestDigit(n);
        int res=PrintLargestDigit(n)-PrinSmallestDigit(n);
        System.out.println("difference of biggest digit and smallest digit of the number.:->  "+res);
    }
}

// Write a java program to take a user input
// and print the difference of biggest digit
// and smallest digit of the number.
// Input:
// N=42375;
// Output:
// 5
