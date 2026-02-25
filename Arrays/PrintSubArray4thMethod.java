package Arrays;

import java.util.*;

public class PrintSubArray4thMethod {
    public static void PrintSubArray(int arr[]){
        for(int i=0;i<arr.length;i++){
            int sum=0;
            List<Integer> l=new ArrayList<>();
            for(int j=i;j<arr.length;j++){
                l.add(arr[j]);
                sum=sum+arr[j];
                 System.out.println(l+" ==>"+sum);
               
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
