package Arrays430cCLass;
public class Q21RotatedTheArrays {
    public static void Reverse(int a[], int si,int ei){
        while (si<ei) {
            int temp=a[si];
            a[si]=a[ei];
            a[ei]=temp;
        si++;
        ei--;    
        }
    }
    public static int [] Rotate(int [] a,int k){
        k=k%a.length;
        Reverse(a, 0,a.length-1);
        Reverse(a, 0, k-1);
        Reverse(a, k, a.length-1);
        return a;
    }
    public static void main(String[] args) {
       int  array[] = {1,2,3,4,5,6,7};
       int k=2;
       int []p=Rotate(array,k);
       System.out.println("\nRoatated Arrays Is :");
       for(int i=0;i<p.length;i++){
        System.out.print(p[i]+" ");
       }
    }
}
