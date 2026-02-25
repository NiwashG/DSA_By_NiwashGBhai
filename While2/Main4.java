package While2;

import java.util.Scanner;

public class Main4 {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in) ;
       System.out.println("Enter the vlues of n:-> "); 
       int n=sc.nextInt();
       System.out.println("Enter the vlues of i:-> ");
       int i=sc.nextInt();
       int sum=0;
       while (i<=n) {
        sum+=i*i;
        i++;
       }
       System.out.println("sumof square  :->"+sum);
    }
}
 
 
 
 
 

