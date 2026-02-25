package Arrays430cCLass;

public class Q18PalindromicArrays {
    public static boolean isPalindromic(int []p){
        int i=0;
        int j=p.length-1;
        while(i<j){
            if(p[i]!=p[j]){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
    public static void main(String[] args) {
        // int arr[]=new int[]{10 ,20, 30 ,40 ,50, 60, 70};
        int arr[]=new int[]{10 ,20 ,30 ,40 ,30 ,20 ,10};
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println("\nPrint The  Arrays");
        boolean b=isPalindromic(arr);
        if(b==true){
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }
       
    }
}
