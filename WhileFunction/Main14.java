package WhileFunction;

import java.util.Scanner;

public class Main14 {
     public static double SumNumberSeries(int n){
            double i=1.0;
            double sum=0;
            while(i<=n){
                sum+=1.0/(2*i);
               i++;
            }
            return sum;     
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of n:->    ");
        int n=sc.nextInt();
        double result=SumNumberSeries(n);
        System.out.println(" print The sum of below series :->   "+result);
    }
}

// WAJP to print the sum of below series:

// 1

// 2
// +
// 1

// 4
// +
// 1

// 6
// +
// 1

// 8
// ... ... upto 100
