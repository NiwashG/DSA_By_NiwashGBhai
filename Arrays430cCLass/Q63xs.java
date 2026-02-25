package Arrays430cCLass;

public class Q63xs {
    public static void EvenFrequncy(int a[]){
         int n=a.length;
            int max=a[0];
            int min=a[0];
            for(int i:a){
                if(i>max){
                    max=i;
                }else if(i<min){
                    min=i;
                }
            }
            int []frq=new int[max-min+1];
            for(int i=0;i<n;i++){
                frq[a[i]-min]++;
            }
            for(int i=0;i<frq.length;i++){
                System.out.println((i+min)+" is : "+frq[i]);
            }
            System.out.println("\n=========================================================");
            int maxfrq=frq[0];
            int j=0;
            for(int i=0;i<frq.length;i++){
                if(frq[i]>maxfrq){
                    maxfrq=frq[i];
                    j=i;
                } 
            }
            System.out.print((j+min)+" is that number which is occuring MaxFrequncy is :"+maxfrq);
    }
    
    public static void main(String[] args) {
        int []a={12,12,13,14,15,12,16,17,13,14,15,16,11,11,11,11,11,11,11,11,12};
        EvenFrequncy(a);
        
        
    }
}
