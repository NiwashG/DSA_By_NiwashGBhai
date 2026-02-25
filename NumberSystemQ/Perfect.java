package NumberSystemQ;

import java.util.Scanner;

public class Perfect {
    public static boolean PerfectNumber(int n){
        int sum=0;
        int num=n;
        if(n<0){
            return false;
        }
        for(int i=1;i*i<=n;i++){
            if(n%i==0){
                int fact1=i;
                int fact2=n/i;
                if(fact1!=fact2){
                    sum=sum+fact1+fact2;
                }
                else{
                    sum=sum+fact1;
                }
            }
        }
        return sum==num;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value so n for finding factor:  ");
        int n=sc.nextInt();
        Boolean r=PerfectNumber(n);
        System.out.println(r);
    }
}
