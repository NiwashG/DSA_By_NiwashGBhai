package WhileFunctionIII;

import java.util.Scanner;

public class Main29 {
    public static void getCountBit(int n){
        int count1=0;
        int count0=0;
        
        while (n>0) {
            if(n%2==0){
                count0++;
            }
            else{
                count1++;
            }
            n=n/2;
        }
        System.out.println("0 Bits Present in this number "+count0);
        System.out.println("1 bits present in this number "+count1);
        
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n for finding binary ");
        int n=sc.nextInt();
        getCountBit(n);


    }
}
// WAJP to take user input and count the number
// of 0’s bits and 1’s bits in that number.
