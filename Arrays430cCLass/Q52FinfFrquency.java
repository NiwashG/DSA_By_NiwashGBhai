package Arrays430cCLass;

public class Q52FinfFrquency {
    public static void FinfFrquency(int a[]){
        int max=a[0];
        int min=a[0];
        for(int i:a){
            if(i>max){
                max=i;
            }
            else if(i<min){
                min=i;
            }
        }
        int frq[]=new int[max-min+1];
        for(int i=0;i<a.length;i++){
            frq[a[i]-min]++;
        }

        for(int i=0;i<frq.length;i++){
            if(frq[i]>0){
                System.out.println((i+min)+" is : "+frq[i]+" times");
            }
        }
    }
    public static void main(String[] args) {
        int a[]={12,12,1,2,13,12,12,13,1,1,113};
        System.out.println("======================================");
        FinfFrquency(a);

    }
}
