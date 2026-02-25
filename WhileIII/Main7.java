package WhileIII;

import java.util.Scanner;

public class Main7 {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
            System.out.println("Enter the value sof n :");
            int n=sc.nextInt();
            int rem=0;
            int count=0;
            while (n>0) {
                rem=n%10;
                n=n/10;
                count++;
              
    }
    System.out.println(count);
    }
}

// Write a java program to take a user input and count the total digit of the number.
// Input:
// N=43705;
// Output:
// 5

