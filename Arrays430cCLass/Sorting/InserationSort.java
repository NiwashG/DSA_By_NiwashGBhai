package Arrays430cCLass.Sorting;

public class InserationSort {
    public static void InserationSort1(int a[]){
        for(int i=1;i<a.length;i++){
            int pivot=a[i];
            int j=i-1;
            while (j>=0 && a[j]>pivot) {
                 a[j+1]=a[j];
            j--;     
            }
            a[j+1]=pivot;
        }

        for(int i:a){
            System.out.print(i+" ");
        }
    }
    public static void main(String[] args) {
        int a[]={100,90,12,19,31,1,3,1,11,121};
        for(int i:a){
            System.out.print(i+" ");
        }
        System.out.println("\n===============================================");
        InserationSort1(a);
      
    }
}
