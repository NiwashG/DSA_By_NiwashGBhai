package WhileFunctionIII;
import java.util.*;
public class Main1 {
    public static void PrintRightToLeft(int n){
        int rem=0;
        while(n>0){
            rem=n%10;
            System.out.println(rem);
            n=n/10;
        }       
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n :->  ");
        int n=sc.nextInt();
        PrintRightToLeft(n);
    }
}
// Q:1
// Write a java program to take a user input and print each
// digits of the number one by one from right to left.
// Input:
// N=43705;
// Output:
// 5
// 0
// 7
// 3
// 4
