package Sorting;

public class MergeSort3 {
    public static void MergeSort(int arr[],int si,int ei){
        if(si>=ei){
            return;
        }
        int mid=si+(ei-si)/2;
        MergeSort(arr,si,mid);
        MergeSort(arr,mid+1,ei);
        Merg(arr, si, mid, ei);

    }
    public static void Merg(int arr[],int si,int mid,int ei){
        int temp[]=new int[ei-si+1];
        int i=si;
        int j=mid+1;
        int k=0;
        while (i<=mid && j<=ei) {
            if(arr[i]<arr[j]){
                temp[k++]=arr[i++];
            }
            else{
                temp[k++]=arr[j++];
            }
        }
        while (i<=mid) {
            temp[k++]=arr[i++];
        }
        while (j<=ei) {
            temp[k++]=arr[j++];
        }




        //copy
        for( k=0,i=si;k<temp.length;i++,k++){
            arr[i]=temp[k];
        }
    }
    public static void main(String[] args) {
          int arr[]={90,2,39,-1,47,4,5,1};
        System.out.println("Before Sorting...............................................");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }

       MergeSort(arr,0,arr.length-1);


        System.out.println("\nAfter Sorting...............................................");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
