package WhileFunctionIII;
import java.util.*;
public class Main8 {
    public static int GetCountDigit(int n){
        int rem=0;
        int count=0;
        while(n>0){
            rem=n%10;
            if(rem==0)
                 count++;
        n=n/10;
           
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
// and count how many 0 digit is in number.
// Input:
// N=430705;
// Output:
// 2
