package WhileFunctionIII;
import java.util.*;
public class Main3 {
    public static void PrintOddDigitOfNumber(int n){
        int rem=0;
        while(n>0){
            rem=n%10;
            if(rem%2!=0){
                System.out.println(rem);
            }
            n=n/10;
        }  
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n :->  ");
        int n=sc.nextInt();
        PrintOddDigitOfNumber(n);
    }
}


// Write a java program to take a user input
// and print each odd digits of the number
// one by one.
// Input:
// N=43705;
// Output:
// 5
// 7
// 3
