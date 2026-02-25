package Sorting;

import java.util.Scanner;

public class BubbleSortOn {
    public static void BubbleSortOn(int arr[]){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
    }
    public static void main(String[] args) {
         int arr[]={64,25,12,22,11,89};
        // Scanner sc=new Scanner(System.in);
        // System.out.println("Enter the size of Arrays ");
        // int n=sc.nextInt();
        // int arr[]=new int[n];
        
        // for(int i=0;i<arr.length;i++){
        //     arr[i]=sc.nextInt();
        // }
        System.out.println("Before Bubble sorting >>>>>>>>");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+"  ");
        }
        System.out.println();
        System.out.println("*****************************************************************");
        System.out.println("After Bubble sorting >>>>>>>>>>>>>>>>>");
        BubbleSortOn(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+"  ");
        }
    }
}
