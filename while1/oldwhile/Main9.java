package while1.oldwhile;

import java.util.Scanner;

public class Main9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of n:->  ");
        int n=sc.nextInt();
        int i=1;
        int count=0;
        while(i<=n/2){
            if(n%i==0){
                count++;
            }
            i++;
        }
        System.out.println("Total Factors are: "+count);
        System.out.println("\nended loop ! ");
    }
}
// WAJP to count the factors of a number.(number itself excluded)
// i/p: 28
// o/p: Total Factors are: 5
