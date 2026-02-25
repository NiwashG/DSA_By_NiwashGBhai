package Arrays;

public class Q1ByRe {
    public static void Update(int arr[]){
        for(int i=0;i<=arr.length-1;i++){
            arr[i] +=1;
        }
    }
    public static void main(String[] args) {
        int [] arr={98,99,97};
         System.out.print("Print original Arrays ");
        for(int i=0;i<=arr.length-1;i++){
            System.out.print(+arr[i]+" ");
        }
         System.out.println();
        Update(arr);
        System.out.println();
         System.out.print("Print After updated arrays     ");
        for(int i=0;i<=arr.length-1;i++){
            System.out.print(arr[i]+" ");
        }

    }
}
