package Arrays430cCLass;

public class Q57isUnique {
    public static boolean isUnique(int []a){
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
            for(int i=0;i<a.length;i++){
                frq[a[i]-min]++;
            }
            for(int i=0;i<frq.length;i++){
                if(frq[i]>1){
                    return false;
                }
            }
            return true;
    }
    public static void main(String[] args) {
        int []a={12,13,14,15,12,16,17};
       boolean b= isUnique(a);
       System.out.print("Arrays contains Unique Values "+b);


    }
}
