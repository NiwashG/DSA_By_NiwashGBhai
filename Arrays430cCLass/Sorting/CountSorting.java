package Arrays430cCLass.Sorting;

public class CountSorting {
    public static int[] CountSorting1(int a[]){
        int max=a[0],min=a[0];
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
        int j=0;
        for(int i=0;i<frq.length;i++){
            while (frq[i]-->0) {
                a[j++]=i+min;
            }
        }
        return a;

    }
    public static void main(String[] args) {
        int a[]={12,1,2,1,1,12,11,14,15};
        for(int i:a){
            System.out.print(i+" ");
        }
        System.out.println("\n==============================");
        a=CountSorting1(a);
        for(int i:a){
            System.out.print(i+" ");

        }
    }

}
