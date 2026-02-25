package ArrayBasic;
import java.util.Scanner;
public class PrintCountAllthreDigitNumber {
    public static int GetLength(int n){
        int count=0;
        while (n>0) {
            n=n/10;
            count++;
        }
        return count;
    }
    public static void evenIndexElements(int ar[],int k){
        int count=0;
        for(int i=0;i<ar.length;i++){
            int r=GetLength(ar[i]);
            if(r==k){
                count++;
                System.out.println(ar[i]+" ");
            }
           
        } 
        System.out.println("Total Number of k number of digit :-"+count);   
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size Of Arrays :-  ");
        int n=sc.nextInt();
        System.out.println("Enter the values of k");
        int k=sc.nextInt();
        int [] arr=new int[n];
        System.out.println("Enter the emlemets of Array Is     ");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("print the emlemets of Array Is     ");
        for(int x:arr){
            System.out.print(x+ " ");
        }
        System.out.println("\n===========================");
        evenIndexElements(arr,k);
    }
}
