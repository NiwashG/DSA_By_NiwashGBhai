package Sorting;

public class MergeSortP {
    public static void MergeSor(int arr[],int si,int ei){
        if(si>=ei){
            return;
        }
        int mid=si+(ei-si)/2;
        MergeSor(arr,si,mid);
        MergeSor(arr,mid+1,ei);
        Merge(arr, si, mid, ei);
    }
    public static void Merge(int arr[],int si,int mid,int ei){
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
        for(k=0,i=si;k<temp.length;k++,i++){
            arr[i]=temp[k];
        }
    }
    public static void main(String[] args) {
         int arr[]={90,2,39,-1,47,4,5,1};
        System.out.println("Before Sorting...............................................");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }

       MergeSor(arr,0,arr.length-1);


        System.out.println("\nAfter Sorting...............................................");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
