package Arrays430cCLass;

public class Q23RotatedByOneLeft {
    public static int[] Q22RotatedByOneLeft1(int ar[]){
        int temp=ar[0];
        for(int i=0;i<ar.length-1;i++){
            ar[i]=ar[i+1];
        }
        ar[ar.length-1]=temp;
        return ar;
    }
    public static void main(String[] args) {
        int a[]={10 ,20 ,30 ,40 ,50 ,60 ,70};
        int arr[]= Q22RotatedByOneLeft1(a);
        System.out.println("\nRotated the Arrays From left ");
        for(int i:arr){
            System.out.print(i+" ");
        }

    }
}
