package NumberSystem;

import java.util.Scanner;

public class Main4 {
    public static boolean GetPerfectnumber(int n){
        int sum=0;
        int num=n;
        for(int i=1;i<=n/2;i++){
            if(n%i==0){
                sum+=i;
               
            }
        }
        return sum==num;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of number =>  ");
        int a=sc.nextInt();
        System.out.println("Enter the vlues of number till last  =>  ");
        int range=sc.nextInt();
        int count=0;

        for(int i=a;i<=range;i++){
        if(GetPerfectnumber(i)){
            System.out.println("Yes given number is perfect number  "+i);
            count++;
        }
        else{
             System.out.println(" given number is not perfect number");
        }
    }
    System.out.println("Total number of perfect number    "+count);
    }
}

// WAJP to print and count all the perfect numbers
// in the given range.
