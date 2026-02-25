package NumberSystemQ.NumberSystempdf;

import java.util.Scanner;

public class perfectNumberInRange {
    public static boolean perfectNumberInRange(int n){
        int sum=1;
        int num=n;
        if(n<=1){
            return false;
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
        return sum==num;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of start:  ");
        int start=sc.nextInt();
        System.out.println("Enter the values of end:  ");
        int end=sc.nextInt();
        int count=0;
        for(int i=start;i<=end;i++){
            if(perfectNumberInRange(i)){
                System.out.print(i+" ");
                count++;
            }
        }
        System.out.println("\nTotal number of perfect Number is "+count);
    }
}
