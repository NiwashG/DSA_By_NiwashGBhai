package Arrays430cCLass;

public class Q1ArraySwap {
    public static void ArraySwap(int [] arr,int [] arr1){
        int temp[]=arr;
        arr=arr1;
        arr1=temp; 
        PrintArrays.PrintArrays(arr);
        PrintArrays.PrintArrays(arr1);
    }
    public static void main(String[] args) {
         int arr[]={1,2,3,4,5,6,7};
         int arr1[]={10,20,30,40,50};
         PrintArrays.PrintArrays(arr);
         PrintArrays.PrintArrays(arr1);
         System.out.println("\nAfter swaping :************************************************");
         ArraySwap(arr, arr1);
       
    }
}




// WAJP to swap two arrays.