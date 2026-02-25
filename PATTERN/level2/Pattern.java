package PATTERN.level2;
import java.util.Scanner;
public class Pattern {
    public static void  PrintPattern(int n){
        int PatternWidth=2*n-1;
        int space=0;
        int mid=n/2+1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=space;j++){
               System.out.print("  ");
           }
            for(int j=1;j<=PatternWidth;j++){
              if(j<=PatternWidth/2+1){
                 System.out.print(j+" ");
               }else{
                System.out.print((PatternWidth - j + 1)+" ");
               }
           }
            space++;
            PatternWidth-=2;
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enetre the vlues of n ->     ");
        int n=sc.nextInt();
        PrintPattern(n);
    }
}
