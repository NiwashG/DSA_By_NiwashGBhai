package while1;

import java.util.Scanner;

// WAJP to print all the numbers from 10 to
// 1.
public class Main2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number :->    ");
        int n=sc.nextInt();
        // int i=;
        while(n>0){
            System.out.print(n+" ");
            n--;
        }
        System.out.println("\nLoop is ended! ");
    }
    
}
