package NumberSystemQ.NumberSystempdf;

import java.util.Scanner;

public class KthPerfectNumber {
    public static boolean isPerfect(int n){
        int sum=1;
        int num=n;
        if(n<1){
            return false;
        }
        for(int i=2;i*i<=n;i++){
            if(n%i==0){
                int fact1=i;
                int fact2=n/i;
                if(fact1!=fact2){
                    sum+=fact1+fact2;
                }else{
                    sum+=fact1;
                }
            }
        }
        return sum==num;

    }
    public static int KthPerfectNumber(int k){
        int count =0;
        for(int i=2; ;i++){
           if( isPerfect(i)){
              count++;
              if(count==k){
                
                return i;
              }
           }
        }
        
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of k  ");
        int k=sc.nextInt();
        int r= KthPerfectNumber(k);
        System.out.println(r);
        
    }
}
