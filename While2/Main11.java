package While2;

import java.util.Scanner;

public class Main11 {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in) ;
       System.out.println("Enter the vlues of n:-> "); 
       int n=sc.nextInt();
       System.out.println("Enter the vlues of i:-> ");
       int i=sc.nextInt();
       int sum=0;
       while (i<=n) {//1*2*2+2*3*3+3*4*4
       
         sum+=i*(i+1)*(i+1);
       
        i++;
       }
       System.out.println(" even sum of cubes  :->"+sum);
    }
}
