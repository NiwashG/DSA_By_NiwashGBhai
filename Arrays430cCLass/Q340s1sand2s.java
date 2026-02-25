package Arrays430cCLass;

import java.util.Arrays;

public class Q340s1sand2s {
   public static int [] Q340s1sand2s(int a[]) {
    int count0=0;
    int count1=0;
    for(int i:a){
       if(i==0){
        count0++;
       }else if(i==1){
        count1++;
       }
    }
    for(int i=0;i<a.length;i++){
        if(i<count0){
            a[i]=0;
        }
        else if(i<(count0+count1)){
            a[i]=1;
        }else{
            a[i]=2;
        }
    }
    return a;
   }
    public static void main(String[] args) {
        int arr[]={0, 2, 0, 1, 2, 1, 0, 2};
        System.out.println("Arrays before shifting "+Arrays.toString(arr));
        arr=Q340s1sand2s(arr);
        System.out.println("Arrays before shifting "+Arrays.toString(arr));
    }
}
