package NumberSystem;

import java.util.Scanner;

public class countFactor {
    public static void countFactor(int n){
        int count=0;
        for(int i=1;i*i<=n;i++){
            if(n%i==0){
                System.out.print(i+" ");
                count++;
            
            if(i!=n/i){
                System.out.print(n/i+" ");
                count++;
            }
        }
            

        }
        System.out.println("count   "+count);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n =>   ");
        int n=sc.nextInt();
        countFactor(n);
    }
}
// WAJP to take user input and print and count
// all the factors of the number.
