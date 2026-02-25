package PATTERN.level2;

import java.util.Scanner;

public class Q28 {
    public static void PrintPattern(int n){
        int PattrenWidth=1;
        char s='O';
        for(int i=1;i<=n;i++){
             
            for(int j=1;j<=PattrenWidth;j++){
               
                System.out.print(s-- +" ");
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
// O 
// N M
// L K J
// I H G F
// E D C B A
