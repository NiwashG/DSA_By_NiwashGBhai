package WhileFunctionIII;

import java.util.Scanner;

public class Main32 {
    public static int ConvertBinaryToDecimal(int n){
        int mul=1;
        int dec=0;
        while (n>0) {
            int bit=n%10;
            dec=dec+bit*mul;
            n=n/10;
            mul*=2;
        }
         return dec;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the only binary form number  number :=>  ");
        int n=sc.nextInt();
        int result=ConvertBinaryToDecimal(n);
        System.out.println("Number is in the from of decimal "+result);

    }
}


// WAJP to take binary input and print its decimal
// representation.
// i/p: 10100
// o/p: 20
