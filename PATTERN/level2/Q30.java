package PATTERN.level2;

import java.util.Scanner;

public class Q30 {
    public static void PrintPattern(int n){
        int PattrenWidth=1;
        char s='A';
        for(int i=1;i<=n;i++){
             
            for(int j=0;j<PattrenWidth;j++){
               
                System.out.print((char)(s+j) +" ");
            }
            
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
// 5
// A 
// A B
// A B C
// A B C D
// A B C D E