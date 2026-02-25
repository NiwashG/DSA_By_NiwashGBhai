package ArrayBasic;

import java.util.Scanner;

public class ToFinfSmallestBiggest {
    public static void ToFinfSmallestBiggest1(int arr[]){
            int max=Integer.MIN_VALUE;
            int min=Integer.MAX_VALUE;
            for(int i=0;i<arr.length;i++){
                    if(max<arr[i]){
                        max=arr[i];
                    }
                    if(min>arr[i]){
                        min=arr[i];
                    } 
              }
            System.out.println("Maximun values of The arrays is : "+max);
            System.out.println("minimun values of arrays is : "+min);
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
        System.out.println("\n===========================");//6388737123
        ToFinfSmallestBiggest1(arr);
    }
}
