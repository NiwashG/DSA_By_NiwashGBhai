package while1;

import java.util.Scanner;

public class Main2a {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number :->    ");
        int n=sc.nextInt();
        System.out.println("Enter the vlues of i;->  ");
        int i=sc.nextInt();
        while(n>=i){
            System.out.print(n+" ");
            n--;
        }
        System.out.println("\nLoop is ended! ");
    }
}
