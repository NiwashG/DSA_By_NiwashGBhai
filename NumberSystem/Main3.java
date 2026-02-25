package NumberSystem;

import java.util.Scanner;

public class Main3 {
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
        int n=sc.nextInt();
        if(GetPerfectnumber(n)){
            System.out.println("Yes given number is perfect number");
        }
        else{
             System.out.println(" given number is not perfect number");
        }
    }
}


// WAJP to check whether a number is perfect
// numbers or not.
