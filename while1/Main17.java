package while1;

import java.util.Scanner;

public class Main17 {
    public static void main(String[] args) {
        // Scanner sc=new Scanner(System.in);
        // System.out.println("Enter the vlues of n :->  ");
        // int n=sc.nextInt();
        // int count=0;
        // int i=1;
        // while (i<=n) {
        //     if(n%i==0){
        //         System.out.print(i+" ");
                
        //         count++;
        //     }
        //     i++;
        // }
        // System.out.println("count all the factors of a number:-> "+count);

        
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of n :->  ");
        int n=sc.nextInt();
        int count=0;
        int i=1;
        while (i<=n/2) {
            if(n%i==0){
                System.out.print(i+" ");
                count++;
            }
            i++;
        }
        System.out.println(n);
        System.out.println("count all the factors of a number:-> "+ ++count);
    }
}


// WAJP to print and count all the factors of
// a number.
// i/p: 28
// o/p: 1 2 4 7 14 28
// Total Factors are: 6