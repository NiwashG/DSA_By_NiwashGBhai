package PATTERN.level2;

import java.util.Scanner;

public class Q31 {
    public static void PrintPattern(int n){
        int PattrenWidth=1;
        char s='E';
        for(int i=1;i<=n;i++){
             
            for(int j=0;j<PattrenWidth;j++){
               
                System.out.print((char)(s-i+1) +" ");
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
// E 
// D D
// C C C
// B B B B
// A A A A A