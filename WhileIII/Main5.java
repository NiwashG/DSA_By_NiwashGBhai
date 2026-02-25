package WhileIII;

import java.util.Scanner;

public class Main5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
            System.out.println("Enter the value sof n :");
            int n=sc.nextInt();
            int rem=0;
            int max=Integer.MIN_VALUE;
            while (n>0) {
                rem=n%10;
                n=n/10;
               if(rem>=max){
                max=rem;
                
               }
    }
    System.out.println(max); 
    }
}
// Write a java program to take a user input and print the biggest digit of the number.
// Input:
// N=43705;
// Output:
// 7

