package NumberSystem;

import java.util.Scanner;

public class Main5 {
    public static boolean IsPrime(int n){
        for(int i=2;i<n;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of n  =>");
        int n=sc.nextInt();
        if(IsPrime(n)){
            System.out.println("This is prime number    "+n);
        }
        else{
            System.out.println("This is not prime number     "+n);
        }
    }
}


// WAJP to take user input and print whether the
// number is Prime number or not.
