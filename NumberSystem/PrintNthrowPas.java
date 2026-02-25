

package NumberSystem;
import java.util.Scanner;
public class PrintNthrowPas {
    public static void PrintPascal(int n){
        int comb=1;
        for(int i=0;i<=n;i++){
            System.out.printf("%-4d",comb);
            comb=comb*(n-i)/(i+1);  
        } 
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlaues of n ");
        int n=sc.nextInt();
        PrintPascal(n);
        

    }
}