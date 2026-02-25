package while1.oldwhile;

import java.util.Scanner;

public class Main8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of n:->  ");
        int n=sc.nextInt();
        int i=1;
        while(i<=n/2){
            if(n%i==0){
                System.out.print(i+" ");
            }
            i++;
        }
        System.out.println("ended loop ! ");
    }
}





// WAJP to print all the factors of a number.(number itself excluded)
// i/p: 28
// o/p: 1	2	4	7	14

