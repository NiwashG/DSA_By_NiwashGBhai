package NumberSystemQ.NumberSystempdf;

import java.util.Scanner;

public class StrongNumber14 {
    public static boolean StrongNumber14(int n){
        int sum=0;
        int num=n;
        while (n>0) {
           int  LastDigit=n%10;
           int fact=1;
           for(int i=LastDigit;i>1;i--){
               fact=fact*i;
               }
            sum=sum+fact; 
            n=n/10;     
        }
        return sum==num;
    }
       
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n  ");
        int n=sc.nextInt();
        boolean r=StrongNumber14(n);
        if(r==true){
            System.out.println("This is Strong Number");
        }
        else{
            System.out.println("This is not Strong Number");
        }

    }
}
