package NumberSystem;

import java.util.Scanner;

public class Permutation {
    public static int getPermutation(int n,int r){
        if(r>n){
            System.out.println("Permutation is not possible");
            return 0;
        }
        int perm=1;
        for(int i=0;i<r;i++){
            perm=perm*(n-i);
        }
        return perm;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlaues of n ");
        int n=sc.nextInt();
        System.out.println("Enter the vliues of r ");
        int r=sc.nextInt();
        int x=getPermutation(n,r);
        System.out.println("Permutation means arrangements of number "+x);
    }
}
