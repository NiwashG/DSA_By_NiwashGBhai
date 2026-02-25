package Arrays430cCLass;
import java.util.Arrays;
public class Q32MoveZeroATStart {
    public static int [] Q32MoveZeroATEnd(int a[]){
        int count=0;
        for(int i:a){
            if(i==0){
                count++;
            }
        }
        for(int i=0;i<a.length;i++){
            if(i<count){
                a[i]=0;
            }
            else{
                a[i]=1;
            }
        }
        return a;
    }
    public static void main(String[] args) {
        int arr[]={7, 0, 2, 6, 0, 4};
        System.out.println("Arrays is : "+Arrays.toString(arr));
        int[] b=Q32MoveZeroATEnd(arr);
        System.out.println("Array is sorted :"+Arrays.toString(b));

    }
}
