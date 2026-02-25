package NumberSystemQ.NumberSystempdf;

import java.util.Scanner;

public class perfectNumber {
    public static void PerfectNumber(int n){
        int sum=1;
        int num=n;
        if(n<0){
            System.out.println("Prefact number is not possible !....");
            return;
        }
        for(int i=2;i*i<=n;i++){
            if(n%i==0){
                int fact1=i;
                int fact2=n/i;
                if(fact1!=fact2){
                    sum+=fact1+fact2;
                }
                else{
                    sum+=fact1;
                }
            }
        }
        System.out.println("Number is given "+num+"and this is perfect number"+sum+"if Both are same");
        
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n:  ");
        int n=sc.nextInt();
        PerfectNumber(n);
    }
}
