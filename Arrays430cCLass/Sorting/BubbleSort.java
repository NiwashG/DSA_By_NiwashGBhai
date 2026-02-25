package Arrays430cCLass.Sorting;

public class BubbleSort {
    public static void BubbbleSort(int []a){
        int n=a.length;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-1-i;j++){
                if(a[j]>a[j+1]){
                    int temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                }
            }
        }
    }
    public static void main(String[] args) {
        int a[]={12,12,13,13,2,1,1,12,11,14,15};
        for(int i:a){
            System.out.print(i+" ");
        }
        System.out.println("\n==============================");
        BubbbleSort(a);
        for(int i:a){
            System.out.print(i+" ");
        }
        System.out.println("\n==============================");

    }
}
