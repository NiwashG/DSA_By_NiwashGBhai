package PATTERN.level2;

import java.util.Scanner;

public class Q33 {
    public static void PrintPattern(int n){
        int PattrenWidth=1;
        int space=n-1;
        
        for(int i=1;i<=n;i++){
              for(int j=1;j<=space;j++){
               
                System.out.print("  ");
            }
            
            for(int j=0;j<PattrenWidth;j++){
               
                System.out.print(i +" ");
            }
            space--;
            PattrenWidth++;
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
//             1 
//           2 2
//         3 3 3
//       4 4 4 4
//     5 5 5 5 5
//   6 6 6 6 6 6
// 7 7 7 7 7 7 7