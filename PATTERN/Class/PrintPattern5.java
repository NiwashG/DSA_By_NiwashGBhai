package PATTERN.Class;

import java.util.Scanner;

public class PrintPattern5 {
    public static void GetPrintPattern(int n){
        int patternWidth=1;
        
        for(int i=1;i<=n;i++){
            for(int j=1;j<=patternWidth;j++){
                System.out.print("  *  ");
            }
            if(i<n/2+1){
                patternWidth++;
            }else{
                patternWidth--;
            }
            System.out.println();
            
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlaue of code :->");
        int n=sc.nextInt();
        if(n%2==0){
           System.out.println("Enter the vlues of n for odd number !");
           return;
        }else{
            GetPrintPattern(n);
        }

    }
}

