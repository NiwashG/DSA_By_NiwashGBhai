package Arrays430cCLass;

public class Q45SecondMax {
    public static int  SecondMax(int a[]){
        int max=Integer.MIN_VALUE;
        int secondMax=Integer.MIN_VALUE;
        for(int i=0;i<a.length;i++){
            if(a[i]>max){
                secondMax=max;
                max=a[i];
               
            }else if(a[i]>secondMax && a[i]!=max)
                secondMax=a[i];
        }
        return secondMax;
    }
    public static void main(String[] args) {
        int[] a= {80, 80, 43, 50, 38, 63, 58, 80};
        int res=SecondMax(a);
        System.out.println(res);
    }
}
