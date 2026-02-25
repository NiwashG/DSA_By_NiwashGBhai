package PATTERN.level2;
import java.util.Scanner;
// A65 B66 C67 D68 E69 F70 G71 H72  I73 J74 K74 L M N O P Q R S T U V W X Y Z
public class Q271 {
    public static void PrintPattern(int n){
          int eStar=n/2+1;
          int sStar=1;
          int rowMid=n/2+1;
          for(int i=1;i<=n;i++){//section -1
            for(int j=1;j<=n/2+1;j++){
                if(j>=eStar){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            if(i<rowMid){ 
                eStar--;
            }else{ 
                eStar++;
            }
            
            for(int j=1;j<=n/2+1;j++){//section 2
                if(i==1 || j==n/2+1 && i<=n/2+1){
                   System.out.print("@ ");
                }
                else{
                    System.out.print("  ");
                }
            }

            int PattrenWidth=n-2;
            for(int j=1;j<=PattrenWidth;j++){  //section 3  
               if(i>rowMid){
                 System.out.print("* ");
               }else{
                 System.out.print("  ");
               }
            
               
            } 

          
            
           
            for(int j=1;j<=n/2+1;j++){//section 4
                if(i==1 || j==1 && i<=n/2+1){
                   System.out.print("@ ");
                }
                else{
                    System.out.print("  ");
                }
            } 
            
            for(int j=1;j<=n;j++){//sectionn 5
                if(j<=sStar){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            if(i<rowMid){ 
                sStar++;
            }else{ 
                sStar--;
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
