package WhileFunction;

import java.util.Scanner;

public class Main2 {
    public static int SumAllEvenNaturalNumber(int n){
            int i=0;
            int sum=0;
            while(i<=n){
                if(i%2==0){
                    sum+=i;
                }
                i++;
            }
            return sum;
    }
    public static void main(String[] args) {
        
    
     Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of n:->    ");
        int n=sc.nextInt();
        int result=SumAllEvenNaturalNumber(n);
        System.out.println("Sum of all Even Natural number :->   "+result);
}
}
// WAJP to print sum of all even numbers
// from 1 to 100.

// 2+4+6+8+.........upto 100
