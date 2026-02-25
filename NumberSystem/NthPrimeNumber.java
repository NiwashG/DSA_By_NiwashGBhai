package NumberSystem;

import java.util.Scanner;

public class NthPrimeNumber {
    public static boolean NthPrimeNumber(int n,int nth){
    //    boolean Is_prime=true;
       for(int i=2;i<n;i++){
        if(n%i==0){
            return false;
        }
       }
       return true;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of n :-  >");
        int n=sc.nextInt();
        System.out.println("Enter the vlues of nth :-  >");
        int nth=sc.nextInt();
        int count=0;
        for(int i=1;i<n;i++){
           if(NthPrimeNumber(n,nth)){
                
            }
    }
        System.out.println("Total Number of prime "+count);
    }
}
// WAJP to take user input and print nth prime
// number.