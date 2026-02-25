package DoWhile;

import java.util.Scanner;

public class Main2 {
    public static long GetPower(long a,long b){
         long pow=1;
         int i=1;
         while (i<=b) {
            pow*=a;
            i++;
         }
         return pow;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        char choice;
        do{
        System.out.println("Enter the base a=   ");
        long a=sc.nextLong();
        System.out.println("Enter the power p=    ");
        long p=sc.nextLong();
        System.out.println("Power of "+a+"  base to powern  of "+p+"=   "+GetPower(a,p) );
        System.out.println("Enter the choice for continue press y or break the loop ");
        choice=sc.next().charAt(0);
        }while(choice=='y');
        System.out.println("Loop is terminated !");
    }
}

// WAJP to print power of a and b and ask user in
// end to press Y/y to continue or any other key to
// exit.
