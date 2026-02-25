package PATTERN.level2;
import java.util.Scanner;
// A65 B66 C67 D68 E69 F70 G71 H72  I73 J74 K74 L M N O P Q R S T U V W X Y Z
public class Q200 {
    public static void PrintPattern(int n){
          int sStar=1;
          int eStar=n;
          int rowMid=n/2+1;
          for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(j<=sStar || j>=eStar){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            if(i<rowMid){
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
        System.out.println("Enter the values of n!  ");
        int n=sc.nextInt();
        PrintPattern(n);
    }
}
