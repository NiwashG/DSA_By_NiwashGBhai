package WhileFunction;

import java.util.Scanner;

public class Main8 {
     public static int SumAllOddSquareNaturalNumber(int n){
            int i=0;
            int sum=0;
            while(i<=n){
               if(i%2!=0){
                sum+=i*i;
               }
               i++;
            }
            return sum;
            
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of n:->    ");
        int n=sc.nextInt();
        int result=SumAllOddSquareNaturalNumber(n);
        System.out.println("Sum of all Square of all odd Natural number :->   "+result);
    }
}

// WAJP to print sum of squares of all odd
// numbers from 1 to 100.

// 1
// 2 + 3

// 2 + 5

// 2 + ⋯ ... upto 100