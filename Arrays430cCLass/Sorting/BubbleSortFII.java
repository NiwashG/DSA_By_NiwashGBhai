package Arrays430cCLass.Sorting;

public class BubbleSortFII {
    public static void BubbbleSort(int a[]){
        int n=a.length;
        for(int i=0;i<n-1;i++){
            boolean falg=true;
            for(int j=0;j<n-1-i;j++){
                if(a[j]>a[j+1]){
                 int temp=a[j];
                 a[j]=a[j+1];
                 a[j+1]=temp;
                 falg=false;
                }
            }
            if(falg){
                return;
            }
        }
    }
    public static void main(String[] args) {
        int a[]={12,12,13,13,14,15,24,12};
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
