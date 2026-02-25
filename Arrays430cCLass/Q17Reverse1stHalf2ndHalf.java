package Arrays430cCLass;

public class Q17Reverse1stHalf2ndHalf {
    public static int [] ReverseTheArrays16(int [] p,int si,int ei){
       
        while (si<=ei) {
             int temp=p[si];
             p[si]=p[ei];
             p[ei]=temp;
        si++;
        ei--;     
        }
        return p;
    }
    public static void main(String[] args) {
        int arr[]=new int[]{10 ,20, 30 ,40 ,50, 60, 70};
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println("\nPrint The Revere Arrays");
        ReverseTheArrays16(arr,0,arr.length/2);
        ReverseTheArrays16(arr,arr.length/2+1,arr.length-1);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
// WAJP to reverse 1st half and 2nd half elements
// of array.

// Shambhu Kumar QSpiders |
// JSpiders, NOIDA

// Q:17

// Original array:10 20 30 40 50 60 70
// Reversed array:40 30 20 10 70 60 50
                //40 30 20 10 70 60 50



