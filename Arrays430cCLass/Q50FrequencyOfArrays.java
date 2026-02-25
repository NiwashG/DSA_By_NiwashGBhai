package Arrays430cCLass;

public class Q50FrequencyOfArrays {
    public static void FrequencyOfArrays(int []a){
        int max=a[0];
        int min=a[0];
        for(int i:a){
            if(i>max){
                max=i;
            }else if(i<min){
                min=i;
            }
        }
        int [] freq=new int[max-min+1];
        for(int i=0;i<a.length;i++){
            freq[a[i]-min]++;
        }

        for(int i=0;i<freq.length;i++){
            if(freq[i]>0){
                System.out.println((i+min)+" is : "+freq[i]+" times ");
            }
        }
    }
    public static void main(String[] args) {
        int a[]={80,80,43,50,38,63,58,80,1,2,1,3};
        
        for(int i:a){
            System.out.print(i+" ");
        }
        System.out.println("\n+++++++++++++++++++++++++++++++++++++++++++++++");
        FrequencyOfArrays(a);
       
    }
}
