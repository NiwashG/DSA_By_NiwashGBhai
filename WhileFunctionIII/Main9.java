package WhileFunctionIII;
import java.util.*;
public class Main9 {
    public static int GetCountDigit(int n,int b){
        int rem=0;
        int count=0;
        while(n>0){
            rem=n%10;
            if(rem==b)
                 count++;
        n=n/10;
           
        }
        return count;  
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n :->  ");
        int n=sc.nextInt();
         System.out.println("Enter the value of b wants to appears :->  ");
        int b=sc.nextInt();
        int result=GetCountDigit(n,b);
        System.out.println("Count Digit of number :->  "+result);
    }
}

// Write a java program to take a user input
// and count how many 3 has appeared in
// the number
// Input:
// N=4373533;
// Output:
// 4
