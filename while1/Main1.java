package while1;

import java.util.Scanner;

// WAJP to print all the numbers from 1 to
// 10.
public class Main1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number :->    ");
        int n=sc.nextInt();
        int i=1;
        while(i<=n){
            System.out.print(i+" ");
            i++;
        }
        System.out.println("\nLoop is ended! ");
    }
}
