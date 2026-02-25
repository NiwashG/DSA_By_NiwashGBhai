package NumberSystemQ.NumberSystempdf;

import java.util.Scanner;

public class HappyNumber20 {
    public static boolean isHappyNumber(int n){//19
        int sum=0;    //81+1=82//64+4=68//
        while (n>0) {
            int LastDigit=n%10;
            sum =sum+LastDigit*LastDigit;
            n=n/10;
        }
        if(sum!=1){
            isHappyNumber(sum);
        }
        
        return true;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the n values of Range   ");
        int n=sc.nextInt();
        if(isHappyNumber(n)){
            System.out.println(n+"    Number is Happy Number");
        }
        else{
            System.out.println(n+"    Number is  not Happy Number");
        }
    }
}
