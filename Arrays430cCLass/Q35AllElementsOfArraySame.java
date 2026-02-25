package Arrays430cCLass;
import java.util.*;
public class Q35AllElementsOfArraySame {
    public static boolean Q35AllElementsOfArraySame(int a[],int b[]){
       
        if(a.length!=b.length){
            return false;
        }
        Arrays.sort(a);
        Arrays.sort(b);
        for(int i=0,j=0;i<a.length;i++,j++){
            if(a[i]!=b[j]){
                return false;
            }
        }
        return true;

    }
    public static void main(String[] args) {
        int a[]={2,3,4,5,6,9};
        int b[]={6,9,2,3,4,5};
        boolean res=Q35AllElementsOfArraySame(a,b);
        System.out.println("Arrays is smae or not : "+res);
        
    }
}
