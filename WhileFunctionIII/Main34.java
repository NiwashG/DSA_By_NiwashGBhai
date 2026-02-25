package WhileFunctionIII;

import java.util.Scanner;

public class Main34 {
    public static boolean CheckTwoAdjecentAreSAme(int n){
        int old=n%10;
        n/=10;
        while (n>0) {
            int bit=n%10;
            if(old==bit){
                return false;
            }
          old=bit;
          n/=10;

        }
        return true;

    }
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.println("Enter the only binary form number  number :=>  ");
        int n=sc.nextInt();
        Boolean result=CheckTwoAdjecentAreSAme(n);
        System.out.println(" two adjacent numbers are not same  "+result);

    }
}


// Write a java program to take a user input and
// return true if any two adjacent numbers are
// not same.
// Input:
// N=4207065;
// Output:

// true
