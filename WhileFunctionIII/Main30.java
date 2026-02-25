package WhileFunctionIII;

import java.util.Scanner;

public class Main30 {
    public static void getBinarry(int n){
        String Binary="";
         while (n>0) {
            Binary=n%2+Binary;
            n=n/2;
         }
         System.out.println(Binary);
         
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n for finding binary ");
        int n=sc.nextInt();
        getBinarry(n);
        
        

    }
}


// WAJP to take user input and print its binary
// representation.
// i/p: 20
// o/p: 10100
