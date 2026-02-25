package Sorting;

import java.util.Scanner;

public class Selection {
    public static void SelectionSort(int arr[]){
        for(int i=0;i<arr.length;i++){
            int minIndx=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[minIndx]>arr[j]){
                    minIndx=j;
                }
               
            }
            int temp=arr[i];
            arr[i]=arr[minIndx];
            arr[minIndx]=temp;
        }
    }
    public static void main(String[] args) {
        // int arr[]={64,25,12,22,11,89};
        
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of Arrays ");
        int n=sc.nextInt();
        int arr[]=new int[n];
        
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Before selection sorting >>>>>>>>");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+"  ");
        }
        System.out.println();
        System.out.println("*****************************************************************");
        System.out.println("After selection sorting >>>>>>>>>>>>>>>>>");
        SelectionSort(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+"  ");
        }

    }
}
