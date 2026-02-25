package Arrays430cCLass;

public class Q46secondLargest {
    public static void   secondLargest(int []a){
            int smallest=Integer.MAX_VALUE;
            int secSmallest=Integer.MAX_VALUE;
            for(int i=0;i<a.length;i++){
                if(a[i]<smallest){
                    secSmallest=smallest;
                    smallest=a[i];
                }
                if(a[i]<secSmallest && a[i]!=smallest){
                    secSmallest=a[i];
                }
            }
            
            System.out.println("smallest Number    :"+smallest);
            System.out.println("Second Smallest Number      :"+secSmallest);

    }
    public static void main(String[] args) {
        int[] a= {80, 80, 43, 50, 38, 63};
        secondLargest(a);
    }
}
