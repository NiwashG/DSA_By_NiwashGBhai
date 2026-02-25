package while1;

import java.util.Scanner;

public class Main1a {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number :->    ");
        int n=sc.nextInt();
        System.out.println("Enter the vlues of i;->  ");
        int i=sc.nextInt();
        while(i<=n){
            System.out.print(i+" ");
            i++;
        }
        System.out.println("\nLoop is ended! ");
    }
}
