package While2;

import java.util.Scanner;

public class Main18 {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in) ;
       System.out.println("Enter the vlues of n:-> "); 
       int n=sc.nextInt();
       System.out.println("Enter the vlues of i:-> ");
       int i=sc.nextInt();
       int sum=0;
       while (i<=n) {
          sum+=1/i*(i+1);
          System.out.println();
        i++;
       }
       System.out.println(" 1/2+1/4.... sum of cubes  :->"+sum);
    }
}
