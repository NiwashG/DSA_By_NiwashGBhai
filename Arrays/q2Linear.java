package Arrays;

public class q2Linear {
    public static void LinearSearch(int arr[],int k){
        for(int i=1;i<=arr.length-1;i++){
               if(arr[i]==k){
                System.out.println("Element found at the index "+i+"at"+arr[i]);
               }
               else{
                System.out.println("Elements not found ");
                
               }
        }
    }
    public static void main(String[] args) {
        int arr[]={20,29,23,49,89,76,48,29,};
        int k=89;
        LinearSearch(arr,k);

    }
}
