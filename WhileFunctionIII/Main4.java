package WhileFunctionIII;
import java.util.*;
public class Main4 {
    public static void PrintDigitGreaterThenFive(int n){
        int rem=0;
        while(n>0){
            rem=n%10;
            if(rem>=5){
                System.out.println(rem);
            }
            n=n/10;
        }  
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n :->  ");
        int n=sc.nextInt();
        System.out.println("Enter the values of a for checking condition :->  ");
        int a=sc.nextInt();
        PrintDigitGreaterThenFive(n);
    }
}
// Write a java program to take a user input
// and print each digits of the number which
// are greater than or equals to 5 one by
// one.
// Input:
// N=43705;
// Output:
// 5
// 7
