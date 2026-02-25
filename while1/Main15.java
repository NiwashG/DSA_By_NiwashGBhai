package while1;

import java.util.Scanner;

public class Main15 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of n :->    ");
        int n=sc.nextInt();
        int i=1;
        while (i<=n) {
            if(n%i==0){
                System.out.print(i+" ");
                
            }
            i++;
        }
        System.out.println("\n Loop is ended! ");
    }
}
// WAJP to print all the factors of a number.
// i/p: 28
// o/p: 1 2 4 7 14 28