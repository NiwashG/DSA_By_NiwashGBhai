package WhileIII;

import java.util.Scanner;

public class Main3 {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
            System.out.println("Enter the value sof n :");
            int n=sc.nextInt();
            int rem=0;
            while (n>0) {
                rem=n%10;
                n=n/10;
               if(rem%2!=0){
                System.out.println(rem);
               }
    }
    }
}
// Write a java program to take a user input and print each odd digits of the number one by one.
// Input:
// N=43705;
// Output:
// 5
// 7
// 3
