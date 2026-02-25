package Arrays;

public class PrintSubArrays2ndMethod {
    public static void PrintSubArray(int arr[]){
        for(int i=0;i<arr.length;i++){
            String s="";
            for(int j=i;j<arr.length;j++){
                s=s+arr[j]+" ";
                System.out.println(s);
            }
           
        }
       
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6};
        int n=arr.length;
        PrintSubArray(arr);
        System.out.println("Total number of subArrays :"+n*(n-1)/2);
    }
}
