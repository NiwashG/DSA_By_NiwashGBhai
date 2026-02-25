package Arrays430cCLass;

public class Q15SwapIndexWise {
    public static int [] ReverseTheArrays16(int [] p,int si,int ei){
             int temp=p[si];
             p[si]=p[ei];
             p[ei]=temp;    
        
        return p;
    }
    public static void main(String[] args) {
        int arr[]=new int[]{10 ,20, 30 ,40 ,50, 60, 70};
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println("\nPrint The Resulantent Arrays");
        ReverseTheArrays16(arr,1,5);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
// WAJP to swap two index values of the array.
// Original array:10    20    30 40 50   60   70
// Swapped array:10 60 30 40 50 20 70

