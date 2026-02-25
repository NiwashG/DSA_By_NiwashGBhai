// package NumberSystem;

// public class Combination {
    
// }

package NumberSystem;

import java.util.Scanner;

public class Combination {
    public static int getPermutation(int n,int r){
        if(r>n){
            System.out.println("Permutation is not possible");
            return 0;
        }
        int comb=1;
        for(int i=0;i<r;i++){
            comb=comb*(n-i)/(i+1);
        }
        return comb;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlaues of n ");
        int n=sc.nextInt();
        System.out.println("Enter the vliues of r ");
        int r=sc.nextInt();
        int x=getPermutation(n,r);
        System.out.println("combination means ways of number "+x);
    }
}
