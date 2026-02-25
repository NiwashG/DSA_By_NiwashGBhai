package Arrays430cCLass;

public class Q46SecondSmallest {
    public static int  SecondMax(int a[]){
        int min=Integer.MAX_VALUE;
        int secondMin=Integer.MAX_VALUE;
        for(int i=0;i<a.length;i++){
            if(a[i]<min){
                secondMin=min;
                min=a[i];
               
            }else if(a[i]<secondMin && a[i]!=min)
                secondMin=a[i];
        }
        return secondMin;
    }
    public static void main(String[] args) {
        int[] a= {80, 80, 43, 50, 38, 63, 58, 80};
        int res=SecondMax(a);
        System.out.println(res);
    }
}