package ArrayBasic;

import java.util.Scanner;

public class BiggerThenAverage {
    public static int AverageOfArraysElemets(int arr[]){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        return sum/arr.length;
    }
    public static void PrintElemets(int arr[]){
        double k=AverageOfArraysElemets(arr);
        for(int i=0;i<arr.length;i++){
              if(arr[i]>k){
                System.out.print(arr[i]+" ");
              } 
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size Of Arrays :-  ");
        int n=sc.nextInt();
       
        int [] arr=new int[n];
        System.out.println("Enter the emlemets of Array Is     ");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("print the emlemets of Array Is     ");
        for(int x:arr){
            System.out.print(x+ " ");
        }
        System.out.println("\n===========================");
        PrintElemets(arr);
    }
}
