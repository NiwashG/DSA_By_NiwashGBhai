 package Arrays430cCLass;

import java.util.Scanner;

public class Q26RemoveElementsFromPosition {
    public static int [] Q26RemoveElementsFromPosition1(int ar[],int index){
            int b[]=new int[ar.length-1];
            if(index<0 || index>=ar.length-1){
            System.out.println("\nCan't be removed ");
            return  ar ;
        }
            for(int i=0;i<b.length;i++){
                    if(i<index){
                        b[i]=ar[i];
                    }else{
                        b[i]=ar[i+1];
                    }
            }
            return b;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the index for removing the index +  ");
        int index=sc.nextInt();
        int arr[]={10 ,20 ,30 ,40 ,50 ,60 ,70};
        for(int i:arr){
            System.out.print(i+" ");
        }
       
        System.out.println();
        arr=Q26RemoveElementsFromPosition1(arr,index);
       
        for(int i:arr){
            System.out.print(i+" ");
        }


    }
    
}