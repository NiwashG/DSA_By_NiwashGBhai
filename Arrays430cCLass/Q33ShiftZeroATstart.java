package Arrays430cCLass;

import java.util.Arrays;

public class Q33ShiftZeroATstart {
    public static int [] ShiftZeroATstart(int []a){
        int count=0;
        for(int i:a){
            if(a[i]==0){
                count++;
            }
        }
        for(int i=0;i<a.length;i++){
            if(i<count){
                a[i]=0;
            }
            else{
                a[i]=1;
            }
        }
        return a;
    }
    public static void main(String[] args) {
        int []a={0, 1, 1, 0, 0, 1, 0, 0};
        System.out.println("Arrays before shifting "+Arrays.toString(a));
        a=ShiftZeroATstart(a);
        System.out.println("Arrays before shifting "+Arrays.toString(a));

    }
}
