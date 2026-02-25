package NumberSystem;

import java.util.Scanner;

public class Main1 {
    public static void getFactor(int n){
        int count=0;
        for(int i=1;i<=n;i++){
              if(n%i==0){
                System.out.println("factor of n :->  "+i);
                count++;
              }
        }
        System.out.println("Total number of factor   :-> "+count);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of n :-  >");
        int n=sc.nextInt();
        getFactor(n);

    }
}

// WAJP to take user input and print and count
// all the factors of the number.
