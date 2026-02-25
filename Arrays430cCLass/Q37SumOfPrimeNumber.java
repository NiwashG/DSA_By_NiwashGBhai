package Arrays430cCLass;
public class Q37SumOfPrimeNumber {
    public static boolean isPrime(int n){
        if(n<2){
            return false;
        }
        if(n==2 || n==3){
            return true;
        }
        if(n%2==0){
            return false;
        }
        for(int i=3;i*i<=n;i+=2){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static void Q36PrintAllPrimeNumber(int ar[]){
        int sum=0;
        for(int i:ar){
            if(isPrime(i)){
               sum+=i;
            }
        }
        System.out.println("Sum of All Prime Number is : "+sum);
    }
    public static void main(String[] args) {
        int a[]={1,2,3,4,5,6,7,8,9,6,11,13,14};
        Q36PrintAllPrimeNumber(a);
    }
}
