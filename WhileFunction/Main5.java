package WhileFunction;

import java.util.Scanner;

public class Main5 {
      public static int SumAllCubeNaturalNumber(int n){
            int i=0;
            int sum=0;
            while(i<=n){
                sum+=i*i*i;
                i++;
            }
            return sum;
            
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of n:->    ");
        int n=sc.nextInt();
        int result=SumAllCubeNaturalNumber(n);
        System.out.println("Sum of all cube Natural number :->   "+result);
    }
}
