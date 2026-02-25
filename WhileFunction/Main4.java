package WhileFunction;

import java.util.Scanner;

public class Main4 {
    public static int SumAllOddNaturalNumber(int n){
            int i=0;
            int sum=0;
            while(i<=n){
                sum+=i*i;
                i++;
            }
            return sum;
            
    }
    public static void main(String[] args) {
        
    
     Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of n:->    ");
        int n=sc.nextInt();
        int result=SumAllOddNaturalNumber(n);
        System.out.println("Sum of all Odd Natural number :->   "+result);
}
}


// WAJP to print sum of squares of all
// natural numbers from 1 to 100.

// 1
// 2 + 2

// 2 + 3

// 2 + ⋯ ... upto 100
