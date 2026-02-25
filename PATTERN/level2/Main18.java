package PATTERN.level2;

import java.util.Scanner;

public class Main18 {
    public static void GetPattern(int n){
        for(int i=1;i<=n;i++){
           
            for(int j=1;j<=i;j++){
               
                System.out.print(i%2+" ");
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
