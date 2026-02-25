

package WhileFunction;

import java.util.Scanner;

public class Main19 {
     public static int factorial(int n){//1*2*3*4*5*6
          int i=1;
          int res=1;
          while (i<=n) {
            res*=i;
            i++;
          }
          return res;
        
           
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of n:->    ");
        int n=sc.nextInt();
        int result=factorial(n);
        System.out.println(" print factorial of that number :->   "+result);
    }
}

// WAJP to accept a input from user and
// print factorial of that number.
// i/p: 6
// o/p: 6!= 720
