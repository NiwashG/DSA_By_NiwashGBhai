package Arrays430cCLass;

import java.util.Arrays;

public class Q30ArraysIsIncreasing {
    public static boolean isArraysIsIncreasing(int a[]){
        for(int i=1;i<a.length;i++){
            if(a[i]<=a[i-1]){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int arr[]={2, 3, 7, 8, 9};
        System.out.println("Array is : "+Arrays.toString(arr));
        Boolean r=isArraysIsIncreasing(arr);
        System.out.println("isArrays Is Increasing is  : "+r);
        
    }
}
