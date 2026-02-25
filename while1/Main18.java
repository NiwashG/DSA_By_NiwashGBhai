package while1;

import java.util.Scanner;

public class Main18 {
    public static void main(String[] args) {
         
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of n :->  ");
        int n=sc.nextInt();
        int i=2;
        int count=0;
        while (i<=n-1) {
            if(n%i==0){
                System.out.println("Not");
                count++;
                break;
                
            }
            i++;
        }
        if(count==0)
        System.out.println("Yes");
        
    }
}
// WAJP to print a number is a prime
// number or not.