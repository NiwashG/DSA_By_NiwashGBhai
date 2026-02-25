package Arrays430cCLass;

public class Q64 {
    public static void PrintElements(int a[]){
        int max=a[0];
        int min=a[0];
        for(int i:a){
            if(i>max){
                max=i;
            }else if(i<min){
                min=i;
            }
        }
        int frq[]=new int[max-min+1];
        for(int i:a){
            frq[i-min]++;
        }
        int maxFrq=frq[0];
        for(int i:frq){
            if(i>maxFrq){
                maxFrq=i;
            }
        }


        int small=Integer.MAX_VALUE;
        for(int i=0;i<frq.length;i++){
            if(frq[i]==maxFrq){
                int vales=i+min;
                if(vales<small){
                    small=vales;
                }
            }
        }
        System.out.println("smallets elements of Arrays is : "+small);
        System.out.println("Maxium Frequncy  : "+maxFrq);

    }
    public static void main(String[] args) {
       int [] arr = {5, 5,1, 1,1, 2, 2,10};
       PrintElements(arr);
    }
}
