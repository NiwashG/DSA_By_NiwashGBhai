package Arrays430cCLass;

public class ByHashingFrequence {
    public static void ByHashingFrequence(int a[]){
        int max=a[0];
        int min=a[0];
        for(int i:a){
            if(i>max){
                max=i;
            }else if(i<min){
                min=i;
            }
        }
        int []frque=new int[max-min+1];
        for(int i=0;i<a.length;i++){
            frque[a[i]-min]++;
        }


        for(int i=0;i<frque.length;i++){
            if(frque[i]>0){
                System.out.println((i+min)+" is : "+frque[i]+" times");
            }
        }

    }
    public static void main(String[] args) {
        int []a={12,1,3,1,12,13,14,15,13,12};
        ByHashingFrequence(a);
    }
}
