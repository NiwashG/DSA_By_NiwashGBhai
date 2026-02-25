package ArraysOld;
import java.util.Scanner;
public class Q1 {
    public static int PrintBiggest(int arr[]){
        int biggest=Integer.MIN_VALUE;
        for(int i=0;i<=arr.length-1;i++){
            if(arr[i]>biggest){
                biggest=arr[i];
            }
        }
        return biggest;
    }
    public static int PrintSmallest(int arr[]){
        int smallest=Integer.MAX_VALUE;
        for(int i=0;i<=arr.length-1;i++){
            if(arr[i]<smallest){
                smallest=arr[i];
            }
        }
        return smallest;
    }
   public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the size of Arrays ");
    int n=sc.nextInt();
    int arr[]=new int[n];
    System.out.println("Enter the elements of Arrays ");
    for(int i=0;i<=n-1;i++){
        arr[i]=sc.nextInt();
    }
    System.out.println("Print the elements of Arrays ");
    for(int i=0;i<=n-1;i++){
       System.out.print(arr[i]+"   ");
    }
    System.out.println();
    System.out.println("Biggest elements of Arrays  "+PrintBiggest(arr));
    System.out.println("Smallest elements of the Arrays  "+PrintSmallest(arr));
    System.out.println("Diffrence of biggest and smallest elements is  "+(PrintBiggest(arr)-PrintSmallest(arr)));
   } 
}


// Print biggest element , smallest
// elements and their difference from the
// given array.
