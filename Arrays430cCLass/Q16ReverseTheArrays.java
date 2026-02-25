package Arrays430cCLass;

public class Q16ReverseTheArrays {
    public static int [] ReverseTheArrays16(int [] p){
        int si=0,ei=p.length-1;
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
        ReverseTheArrays16(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        
    }
}
