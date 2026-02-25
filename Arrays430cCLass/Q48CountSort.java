package Arrays430cCLass;

public class Q48CountSort {
    public static int[] CountSort(int a[]){
        int max=a[0];
        int min=a[0];
        for(int i:a){
            if(i>max){
                max=i;
            }else if(i<min){
                min=i;
            }
        }
        int freq[]=new int[max-min+1];
        for(int i:a){
            freq[i-min]++;
        }
       int j=0;
       for(int i=0;i<freq.length;i++){
        while (freq[i]-->0) {
            a[j++]=i+min;
        }
       }
  return a;

    } 
    public static void main(String[] args) {
        int a[]={80,80,43,50,38,63,58,80,1,2,1,3};
        System.out.println("\n+++++++++++++++++++++++++++++++++++++++++++++++");
        for(int i:a){
            System.out.print(i+" ");
        }
        a=CountSort(a);
        System.out.println("\n+++++++++++++++++++++++++++++++++++++++++++++++");
        for(int i:a){
            System.out.print(i+" ");
        }

        
    }
}
