package Arrays;

public class PrintSunArray3rdMethod {
    public static void PrintSubArray(int arr[]){

        for(int i=0;i<arr.length;i++){
            StringBuilder st=new StringBuilder();
            for(int j=i;j<arr.length;j++){
                 st.append(arr[j]).append(" ");
                 System.out.println(st);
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
