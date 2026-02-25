package WhileFunctionIII;

import java.util.Scanner;

public class Main27 {
    public static int getCountBit(int n){
        int count=0;
        
        while (n>0) {
            if(n%2==0){
                count++;
            }
            else{
                count++;
            }
            n=n/2;
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n for finding binary ");
        int n=sc.nextInt();
        System.out.println("Bits Present in the number:-   >    "+getCountBit(n));


    }
}

// WAJP to take user input and count the number
// of binary bits in that number when it is
// represented in binary form.

// n=20 {binary=10100}
// o/p
// 5
