package While2;

import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter the vlues of n:-> "); 
       int n=sc.nextInt();
       System.out.println("Enter the vlues of i:-> ");
       int i=sc.nextInt();
       int sum=0;
       while(i<=n){
          if(i%2==0){
            sum=sum+i;
          }
          i++;
       }
       System.out.println("sum:->   "+sum);//2+4+6+8+10

    }

}

// WAJP to print sum of all even numbers from 1 to 100.
// 2+4+6+8+………upto 100

