package PATTERN.Class;
import java.util.Scanner;

public class Pattern11 {
    public static void  GetPattern(int n){
       
        int mid=n/2+1;
        int sStar=1;
        int eStar=n;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(j<=sStar || j>=eStar){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
           
            if(i<mid){
                sStar++;
                eStar--;
            }else{
                sStar--;
                eStar++;
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n :->  ");
        int n=sc.nextInt();
        if(n%2==0){
            System.out.println("Please enter thevvlues of n for odd only !");
        }else{
            GetPattern(n);
        }
    }

}
