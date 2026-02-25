package Arrays430cCLass;

import java.util.Scanner;

public class Q39StoreFirstNPrimeInArrays {
    public static boolean isPrime(int n){
       if(n<2){
        return false;
       }else if(n==2 || n==3){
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
//range ke concept
    public static int [] Q39StoreFirstNPrimeInArrays(int n){
        int [] Primes=new int[n];
        int i=0;
        for(int num=2;;num++){
            if(isPrime(num)){
                Primes[i]=num;
                i++;
                if(i==n){
                    return Primes;
                }
            }
        }


    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("\nStore   First      N Prime    In       Arrays ");
        int n=sc.nextInt();
        int [] a=Q39StoreFirstNPrimeInArrays(n);
        for(int i:a){
            System.out.print(i+" ");
        }
    }
}
