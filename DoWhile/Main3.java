package DoWhile;

import java.util.Scanner;

public class Main3 {
    public static boolean IsPrime(int n){
        
        for(int i=2;i<n;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        char choice;
       do{
        System.out.println("Enter  the values of n for checking the number   ");
        int n=sc.nextInt();
        if(IsPrime(n)){
            System.out.println("Given number is prime number");
        }
        else{
            System.out.println("Given number is not a prime number");
        }
        System.out.println("Enter you choice for continue press 1 or exit press any thing except 1!");
        choice=sc.next().charAt(0);

        
       }while(choice=='y');

    }

}


// WAJP to check a number is a prime number or
// not and ask user in end to press Y/y to continue
// or any other key to exit.