package Arrays430cCLass;

import java.util.Scanner;

public class EnterArrayByUser {
    public static void EnterArrayByUser(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of Arrays: ");
        int size=sc.nextInt();
        int a[]=new int[size];
        System.out.println("Enter the values of Arrays:  "); 
        for(int i=0;i<a.length;i++){
             a[i]=sc.nextInt();
        }
    }
}
