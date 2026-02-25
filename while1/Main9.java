package while1;

import java.util.Scanner;

// WAJP to print and count all the numbers
// from 1 to 1000 which are divisible by 7
// and also ends with 7.
public class Main9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of n :->    ");
        int n=sc.nextInt();
        System.out.println("Enter the vlues of i;->  ");
        int i=sc.nextInt();
        int count=0;
        while(i<=n){
            if(i%7==0 && i%10==7){
                System.out.println(i);
                i++;
                count++;
            }
            i++;
            
        }
        System.out.println("Total number which is even :->  "+count);
        System.out.println("\nLoop is ended! ");
    }
}
