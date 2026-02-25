package Arrays430cCLass;
import java.util.Arrays;
public class Q31sortedOrder {
    public static Boolean iSsortedOrder(int a[]){
        for(int i=1;i<a.length;i++){
            if(a[i]<a[i-1]){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int arr[]={2, 7, 7, 8, 9};
        System.out.println("Arrays is : "+Arrays.toString(arr));
        boolean b=iSsortedOrder(arr);
        System.out.println("Array is sorted :"+b);

    }
}
