package Arrays430cCLass;

public class Q24RotatedByOneLeft {
    public static void revrese(int ar[],int si,int ei){
        while (si<ei) {
            int temp=ar[si];
            ar[si]=ar[ei];
            ar[ei]=temp;
        si++;
        ei--;    
        }
    }
    public static int[] Q24RotatedByOneLeft1(int [] p,int k){
        k=k%p.length;
        revrese(p, 0, p.length-1);
        revrese(p, 0, p.length-k-1);
        revrese(p, p.length-k, p.length-1);
        return p;
    }
    public static void main(String[] args) {
       int  array[] = {1, 2, 3, 4, 5, 6, 7};
       int k=8;
       int ar[]=Q24RotatedByOneLeft1(array,k);
       System.out.println("\nRoated the arrays by left");

       for(int i:ar){
        System.out.print(i+" ");
       }

    }
}
