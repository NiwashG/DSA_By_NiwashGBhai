
package NumberSystem;
import java.util.Scanner;
public class PascalTriangle {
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
         for(int i=0;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print("  ");
            }
             PrintPascal(i);
         System.out.println();    
         }
    }
}



// Enter the vlaues of n 
// 5
//           1   
//         1   1
//       1   2   1
//     1   3   3   1
//   1   4   6   4   1   
// 1   5   10  10  5   1