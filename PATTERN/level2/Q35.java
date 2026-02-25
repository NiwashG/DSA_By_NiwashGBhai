package PATTERN.level2;

import java.util.Scanner;

public class Q35 {
    public static void PrintPattern(int n){
        int PattrenWidth=1;
        int space=n-1;
        
        for(int i=1;i<=n;i++){
            int num=1;
              for(int j=1;j<=space;j++){
               
                System.out.print("  ");
            }
            
            for(int j=0;j<PattrenWidth;j++){
               
                System.out.print(num++ +" ");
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
//           1 2
//         1 2 3
//       1 2 3 4
//     1 2 3 4 5
//   1 2 3 4 5 6
// 1 2 3 4 5 6 7