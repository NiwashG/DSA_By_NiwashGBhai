package WhileFunction;
import java.util.Scanner;
public class Main1 {
    public static int SumAllNaturalNumber(int n){
        //    int sum=0;
        //    int i=0;
        //    while (i<=n) {
        //        sum+=i;
        //        i++;
        //    }
        //    return sum;
        return n*(n+1)/2;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of n:->    ");
        int n=sc.nextInt();
        int result=SumAllNaturalNumber(n);
        System.out.println("Sum of all Natural number :->   "+result);
    }
}
// Q:1
// WAJP to print sum of all natural
// numbers from 1 to 100.

// 1+2+3+4+.........+100
