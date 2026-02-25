package Arrays430cCLass;
public class Q47Frequency {
    public static void printfrequency(int a[]){
        int min=a[0];
        int max=a[0];
       
        for(int i:a){
            if(min>i){
                min=i;
            }else if(max<i){
                max=i;
            }
        }
        int frq[]=new int[max-min+1];
        for(int i:a){
            frq[i-min]++;

        }
        for(int i=0;i<frq.length;i++){
            if(frq[i]>0){
                System.out.println((i+min)+" is  :"+frq[i]+" Times");
            }
        }
    }
    public static void main(String[] args) {
        int arr[]={12,12,12,14,14,14,14,25,25,25,25};
        printfrequency(arr);
    }
}
