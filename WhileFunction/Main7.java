package WhileFunction;

import java.util.Scanner;

public class Main7 {
     public static int SumAllCubeNaturalNumber(int n){
            int i=0;
            int sum=0;
            while(i<=n){
               if(i%2==0){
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
        int result=SumAllCubeNaturalNumber(n);
        System.out.println("Sum of all cube Even Natural number :->   "+result);
    }
}
