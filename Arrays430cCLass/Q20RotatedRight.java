package Arrays430cCLass;

public class Q20RotatedRight {
    public static void Q20RotatedRight(int [] arr)
    {
        int temp=arr[arr.length-1];
        for(int i=arr.length-2;i>=0;i--){
            arr[i+1]=arr[i];
        }
        arr[0]=temp;

        for(int x:arr){
            System.out.print(x+" ");
        }
    }
    public static void main(String[] args) {
        int arr[]={10 ,20 ,30 ,40 ,50 ,60 ,70};
        System.out.println("\nArrays is : ");
        for(int x:arr){
            System.out.print(x+" ");
        }

        System.out.println("\nRotated the Arrays by one position in right side : ");
        Q20RotatedRight(arr);
        

    }
}
