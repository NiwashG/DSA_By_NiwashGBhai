package Sorting;
public class MergeSort {
    public static void MergeSort(int arr[],int si,int ei ){
        if(si>=ei){
            return;
        }
        int mid=si+(ei-si)/2;
        MergeSort(arr,si,mid);//left
        MergeSort(arr,mid+1,ei);//right
        Merge(arr, si, mid, ei);
    }
    public static void Merge(int arr[],int si,int mid,int ei){
        int tmp[]=new int[ei-si+1];
        int i=si;
        int j=mid+1;
        int k=0;
        while(i<=mid && j<=ei){
            if(arr[i]<arr[j]){               
                tmp[k++]=arr[i++];
            }
            else{
                tmp[k++]=arr[j++];
            }           
        }
        while (i<=mid) {
            tmp[k++]=arr[i++];
        }
        while(j<=ei){
            tmp[k++]=arr[j++];
        }
        for(k=0,i=si;k<tmp.length;k++,i++){
            arr[i]=tmp[k];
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
