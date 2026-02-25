package Arrays430cCLass;

public class Q60 {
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
            for(int i=0;i<frq.length;i++){
                if(frq[i]%2==0){
                    System.out.print(i+min+" ");
                }
            }
            
    }
    
    public static void main(String[] args) {
        int []a={12,12,13,14,15,12,16,17,13,14,15,16};
        EvenFrequncy(a);
        
        
    }
}
