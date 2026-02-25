package PATTERN.Class;
import java.util.Scanner;

public class Pattern10 {
    public static void  GetPattern(int n){
        int num=1;
        int mid=n/2+1;
        int patternWidth=1;
        int space=n/2;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=space;j++){
                System.out.print("\t");
            }
            for(int j=1;j<=patternWidth;j++){
                System.out.print(num++ +"\t\t");
            }
            if(i<mid){
                space--;
                patternWidth++;
            }else{
                space++;
                patternWidth--;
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
