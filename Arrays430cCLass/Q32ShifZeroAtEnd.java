package Arrays430cCLass;

import java.util.Arrays;

public class Q32ShifZeroAtEnd {
    public static void Q32ShifZeroAtEnd(int []a){
        int j=0;
        for(int i=0;i<a.length;i++){
            if(a[i]!=0){
                a[j]=a[i];
                j++;
            }
        }
        while (j<a.length) {
            a[j]=0;
            j++;
        }
       System.out.println("Arrays before shifting "+Arrays.toString(a));
    }
    public static void main(String[] args) {
        int []arr={7, 0, 2, 6, 0, 4};
        System.out.println("Arrays before shifting "+Arrays.toString(arr));
        Q32ShifZeroAtEnd(arr);
        


    }
}
