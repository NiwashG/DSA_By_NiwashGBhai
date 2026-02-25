package Arrays;
public class MergeSort{
    public static void MergeSOrt(int arr[],int si,int mid,int ei){
        int temp[]=new int[ei-si+1];
        int i=si;
        int j=mid+1;
        int k=0;
        while (i<=mid && j<=ei) {
            if(arr[i]>arr[j]){
                temp[k++]=arr[j++];
            }    
          else{
            temp[k++]=arr[i++];
            }
        }
        while(i<=mid){
            temp[k++]=arr[i++];
        }
        while(j<=ei) {
            temp[k++]=arr[j++];
        } 
        //copy
        for(k=0,i=si;k<temp.length;k++,i++){
            arr[i]=temp[k];
        }

    }
    public static void Merge(int arr[],int si,int ei){
        if(si>=ei){
            return;
        }
        int mid=si+(ei-si)/2;
        Merge(arr,si,mid);
        Merge(arr,mid+1,ei);
        MergeSOrt(arr,si,mid,ei);


    }

    public static void main(String[] args) {
        int arr[]={2,0,-9,7,1,4,6};
        int n=arr.length;
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println("\n+++++++++++++++++++++++++++++++++++");
        Merge(arr,0,arr.length-1);
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }

    }
}