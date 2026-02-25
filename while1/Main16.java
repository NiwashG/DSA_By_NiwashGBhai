package while1;

import java.util.Scanner;

public class Main16 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of n :->    ");
        int n=sc.nextInt();
        int i=1;
        int count=0;
        while (i<=n) {
            if(n%i==0){
                System.out.print(i+" ");
                count++;
            }
            i++;
        }
        System.out.print("count the factors of a number :-> "+count);
        System.out.println("\n Loop is ended! ");
    }
}
// WAJP to count the factors of a number.

// i/p: 28
// o/p: Total Factors are: 6