package PATTERN.level2;
import java.util.Scanner;
// A65 B66 C67 D68 E69 F70 G71 H72  I73 J74 K74 L M N O P Q R S T U V W X Y Z
public class Q182 {
    public static void PrintPattern(int n){
        int PattrenWidth=n;
        int space=0;
        int num=1;
        int rowMid=n/2+1;
        for(int i=1;i<=n;i++){  
           
            for(int j=1;j<=space;j++){  
                System.out.printf("    ");
            }
            int colMid=PattrenWidth/2+1;
            for(int j=1;j<=PattrenWidth;j++){
              if(j<colMid){
                 System.out.printf("%4d",(num));
              }else{
                 System.out.printf("%4d",(num));
              }
            }
            num++;
            if(i<rowMid){
                space++;
                PattrenWidth-=2;
            }
            else{
                space--;
                PattrenWidth+=2;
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
// Enter the values of n!  
// 7
//    1   1   1   1   1   1   1
//        2   2   2   2   2
//            3   3   3
//                4
//            5   5   5
//        6   6   6   6   6
//    7   7   7   7   7   7   7