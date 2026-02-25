package Arrays430cCLass;
import java.util.Arrays;
import java.util.Scanner;
public class Q40SieveOfEratosthenesRangePaime {
    public static void Q40SieveOfEratosthenesRangePaime1(int n){
        if(n<2){
            return;
        }
        boolean Primes[]=new boolean[n+1];
        Arrays.fill(Primes,true);
        Primes[0]=false;
        Primes[1]=false;
        for(int i=2;i*i<=n;i++){
            if(Primes[i]){
                for(int j=i*i;j<=n;j+=i){
                    Primes[j]=false;
                }
            }
        }
        int count=0;
        for(int i=2;i<=n;i++){
            if(Primes[i]){
                System.out.print(i+" ");
                count++;
            }
        }
        System.out.println("\nTotal   Primes Number is in Rnage 0 to "+n+" is :"+count);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value sof n for finding first N prime number is ");
        int n=sc.nextInt();
        Q40SieveOfEratosthenesRangePaime1(n);
        
    }
}
