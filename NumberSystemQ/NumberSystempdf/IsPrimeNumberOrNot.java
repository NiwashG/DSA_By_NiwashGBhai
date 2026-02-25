package NumberSystemQ.NumberSystempdf;

import java.util.Scanner;

public class IsPrimeNumberOrNot {
    public static boolean IsPrimeNumberOrNot(int n){
        if(n<1){
            return false;
        }
        else if(n==2 || n==3){
            return true;
        }
        else if(n%2==0){
            return false;
        }
        for(int i=3;i*i<=n;i+=2){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n ");
        int n=sc.nextInt();
        boolean s=IsPrimeNumberOrNot(n);
        if(s==true){
            System.out.println("This is prime number");
        }
        else{
            System.out.println("This is not a prime number");
        }
    }
}
