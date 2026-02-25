package Arrays430cCLass.Sorting;

public class SelectionSort {
    public static void SelectionSort1(int a[]){
        int n=a.length;
        for(int i=0;i<n-1;i++){
            int minIndex=i;
            int minValues=a[i];
            for(int j=i+1;j<n-1;j++){
                if(a[j]<minValues){
                    minIndex=j;
                    minValues=a[j];
                }    
            }
            a[minIndex]=a[i];
            a[i]=minValues;
        }
    }
    public static void main(String[] args) {
        int a[]={12,1,2,1,1,12,11,14,15};
        for(int i:a){
            System.out.print(i+" ");
        }
        System.out.println("\n==============================");
        SelectionSort1(a);
         for(int i:a){
            System.out.print(i+" ");
        }
    }
}
