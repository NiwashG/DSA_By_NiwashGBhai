

package WhileFunction;

import java.util.Scanner;

public class Main20 {
     public static int PowerAToB(int a,int b){//1*2*3*4*5*6
         int res=1;
         while(b>0){
            res*=a;
            b--;
         }
         return res;
           
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of n:->    ");
        int a=sc.nextInt();
         System.out.println("Enter the vlues of n:->    ");
        int b=sc.nextInt();
        int result=PowerAToB(a,b);
        System.out.println(" print power of a to b. :->   "+result);
    }
}
// WAJP to accept two numbers from user
// and print power of a to b.
// i/p: 6 3
// o/p: 6 to power 3 is: 216
