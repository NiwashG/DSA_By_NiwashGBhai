package NumberSystemQ.NumberSystempdf;
import java.util.Scanner;
public class printCountAllPrimeNumberInRangeSumDigit {
     public static boolean isPrime(int n){
        if(n<2)
            return false;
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
    public static int SumOfDigit(int n){
        int sum=0;
        while(n>0){
           int LastDigit=n%10;
               sum+=LastDigit;
               n=n/10;
        }
       return sum; 
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the starting values for given range:");
        int start=sc.nextInt();
        System.out.println("Enter the ending values for given range:");
        int end=sc.nextInt();
        int count=0;
        for(int i=start;i<=end;i++){
            if(isPrime(i)){
                int sum=SumOfDigit(i);
                if(isPrime(sum)){
                    count++;
                    System.out.print(i+ " ");
                }
               
            }
        }
        System.out.println("\nTotal Number of prime number :"+count);
    }
}
