package PATTERN.level2;

import java.util.Scanner;

public class Main274 {
    public static void GetPattern(int n){
        int count=n*(n+1)/2;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=2*i-1;j++){
                System.out.print("*");
               
            }
            count=count-i;


            for(int j=1;j<=n-i+1;j++){
                System.out.print(" ");
            }
             for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=2*i-1;j++){
                System.out.print("*");
               
            }
            count=count-i;

             for(int j=1;j<=n-i+1;j++){
                System.out.print(" ");
            }
             for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=2*i-1;j++){
                System.out.print("*");
               
            }
            count=count-i;
            System.out.println();




            // ???????????????????????????????????????????????????????
            
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n/2+1;j++){
                System.out.print(" ");
            }
             for(int j=1;j<=n;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of n ");
        int n=sc.nextInt();
        GetPattern(n);

    }

}

