package WhileFunction;

import java.util.Scanner;

public class Main9 {
     public static int SumAllOddCubeNaturalNumber(int n){
            int i=0;
            int sum=0;
            while(i<=n){
               if(i%2!=0){
                sum+=i*i*i;
               }
               i++;
            }
            return sum;
            
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of n:->    ");
        int n=sc.nextInt();
        int result=SumAllOddCubeNaturalNumber(n);
        System.out.println(" print sum of cubes of all odd Natural number :->   "+result);
    }
}

// WAJP to print sum of cubes of all odd
// numbers from 1 to 100.

// 1
// 3 + 3

// 3 + 5

// 3 + ⋯ ... upto 100
