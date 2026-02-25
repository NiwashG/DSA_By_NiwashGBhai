package WhileFunctionIII;
import java.util.*;
public class Main14 {
    public static int GetCountDigit(int n){
        int rem=0;
        int count=0;
        while(n>0){
            rem=n%10;
            n=n/10;
            count++;
        } 
        return count;      
    }
        public static int Reduce10By10(int count){
        int a=1;
        int i=1;
        int div=GetCountDigit(count);
        while(i<=div-1){
             a*=10;
             i++;
        } 
        return a;

    }
    public static void P(int n){
        int x=Reduce10By10(n);
         while (x>0) {
            int lastDigit=n/x;
            System.out.println(lastDigit);
            n=n%x;
            x/=10;
         }   
        }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n :->  ");
        int n=sc.nextInt();
        P(n);
        // System.out.println(GetCountDigit(n));
        // System.out.println(PrintLeftToRight(n));

    }
}


// Write a java program to take a user input and print
// each digit of the number from left to right.
// Input:
// N=43705;
// Output:
// 4
// 3
// 7
// 0
// 5
