package WhileFunction;

import java.util.Scanner;

public class Main12 {
     public static int SumNumberSeries(int n){
            int i=0;
            int sum=0;
            while(i<=n){
              sum+=i*i*(i+1);
               i++;
            }
            return sum;
            
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of n:->    ");
        int n=sc.nextInt();
        int result=SumNumberSeries(n);
        System.out.println(" print The sum of below series :->   "+result);
    }
}
// WAJP to print the sum of below series:

// 1
// 2
// ∗ 2 + 2
// 2
// ∗ 3 + 3
// 2
// ∗ 4 ... ... upto 100
