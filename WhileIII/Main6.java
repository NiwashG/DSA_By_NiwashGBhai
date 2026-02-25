package WhileIII;

import java.util.Scanner;

public class Main6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
            System.out.println("Enter the value sof n :");
            int n=sc.nextInt();
            int rem=0;
            int max=Integer.MIN_VALUE;
            int min=Integer.MAX_VALUE;
            while (n>0) {
                rem=n%10;
                n=n/10;
               if(rem>=max){
                max=rem;
                
               }else if(rem<=min){
                min=rem;
               }
    }
    System.out.println(max-min);
    }
}

// Write a java program to take a user input and print the difference of biggest digit and smallest digit of the number.
// Input:
// N=42375;
// Output:
// 5

