
package PATTERN.Class;
import java.util.Scanner;

public class Main12 {
    public static void Pattern(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(i==n/2+1 || j==n/2+1 || j==1 && i<=n/2+1  || i==n && j<n/2+1 || i>
                    n/2+1 && j==n || i==1 && j>n/2+1)
                System.out.print("* ");
                else
                    System.out.print("  ");
            }
           
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlue of n ;->   ");
        int n=sc.nextInt();
        Pattern(n);

    }
}
