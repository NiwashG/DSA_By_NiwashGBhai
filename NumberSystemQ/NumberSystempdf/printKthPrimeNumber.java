package NumberSystemQ.NumberSystempdf;

import java.util.Scanner;

public class printKthPrimeNumber {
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
    public static int KthPrimrNumber(int k){
           int count=0;
           for(int i=1; ;i++){
            if(isPrime(i)){
                count++;
                if(count==k){
                    return i;
                }
            }
               
           }
         
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the values of k th number is prime or not  :");
        int k=sc.nextInt();
        int r=KthPrimrNumber(k);
        System.out.println(r);

    }
}
