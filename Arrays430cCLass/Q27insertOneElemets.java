package Arrays430cCLass;

import java.util.Scanner;

public class Q27insertOneElemets {
    public static int[] Q27insertOneElemets1(int b[], int index){
        int arr[]=new int[b.length+1];
        if(index<0 || index>arr.length){
            System.out.println("can't be add");
            return b;
        }
        for(int i=0;i<arr.length;i++){
            if(i<index){
                arr[i]=b[i];
            }
            else{
                arr[i]=b[i-1];
            }
        }
        return arr;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[]={10 ,20 ,30 ,40 ,50 ,60 ,70};
        for(int i:arr){
            System.out.print(i+" ");
        }
        int index=sc.nextInt();
        System.out.println("\n+++++++++++++++++++++++++++++++++++++++++++++++++");
        arr=Q27insertOneElemets1(arr,index);
        for(int i:arr){
            System.out.print(i+" ");
        }
    }
}
