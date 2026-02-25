package NumberSystemQ.NumberSystempdf;
import java.util.Scanner;
public class alternatePrimeNumberOdd {
    public static boolean isPrime(int n){
        if(n<2){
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
        System.out.println("Enter the values of given range for starting point");
        int start=sc.nextInt();
        System.out.println("Enter the values of given range for ending point");
        int end=sc.nextInt();
        int count=0;
        for(int i=start;i<=end;i++){
            if(isPrime(i)){
                count++;
                if(count%2==0){
                    System.out.print(i+" ");
                }
            }
        }
    }
}

