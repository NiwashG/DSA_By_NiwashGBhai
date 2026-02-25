package NumberSystem;

import java.util.Scanner;

public class CheckPerfect {
    public static boolean CheckPerfect(int n){
        int sum=0;
        int num=n;
        for(int i=1;i*i<=n;i++){
            if(n%i==0){
                sum+=i;
                System.out.println(sum);
                if(i!=n/i){
                    sum+=n/i;
                    System.out.println(sum);
                }
            }
        }
        System.out.println(sum);
        return sum==num;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of n   =>     ");
        int n=sc.nextInt();
        if(CheckPerfect(n)){
             System.out.println("It is perfect number    "+n);
        }else{
            System.out.println("It is not perfect     "+n);
        }
    }
}



// WAJP to check whether a number is perfect
// numbers or not.
