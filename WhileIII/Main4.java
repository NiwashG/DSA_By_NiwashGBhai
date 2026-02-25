package WhileIII;

import java.util.Scanner;

public class Main4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
            System.out.println("Enter the value sof n :");
            int n=sc.nextInt();
            System.out.println("Enter the value sof n :");
            int m=sc.nextInt();
            int rem=0;
            while (n>0) {
                rem=n%10;
                n=n/10;
               if(rem>=m){
                System.out.println(rem);
               }
    }
    }
}
// Write a java program to take a user input and print each digits of the number which are greater than or equals to 5 one by one.
// Input:
// N=43705;
// Output:
// 5
// 7

