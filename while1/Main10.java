package while1;

import java.util.Scanner;

// WAJP to print all the numbers from 1 to
// 100 which are perfect square.
public class Main10 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of n :->    ");
        int n=sc.nextInt();
        System.out.println("Enter the vlues of i;->  ");
        int i=sc.nextInt();
        int count=0;
        while(i*i<=n){
            System.out.print(i*i+" ");
            i++;
            count++;
            
        }
        System.out.println("Total number which is even :->  "+count);
        System.out.println("\nLoop is ended! ");

    }
}
