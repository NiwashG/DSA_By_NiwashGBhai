package WhileFunctionIII;
import java.util.*;
public class Main22 {
    public static int  PrintReverseOfNumber(int n){
        int rev=0;
        
        while(n>0){
           int  rem=n%10;
            rev=rev*10+rem;
            n=n/10;
        } 
        return rev;      
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n :->  ");
        int n=sc.nextInt();
        System.out.println("Reverse of number :->  "+PrintReverseOfNumber(n));
    }
}

// Write a java program to take a user input and reverse
// the number.
// Input:
// N=3745;
// Output:
// 5473
