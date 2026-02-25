package ArrayBasic;
import java.util.Scanner;
public class CountEvenElements {
    public static void evenIndexElements(int ar[]){
        int count=0;
        for(int i=0;i<ar.length;i++){
            if(ar[i]%2==0){
                count++;
                System.out.print(ar[i]+" ");
            }
        }
        System.out.println("Total Even Number is :   "+count);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size Of Arrays :-  ");
        int n=sc.nextInt();
        int [] arr=new int[n];
        System.out.println("Enter the emlemets of Array Is     ");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("print the emlemets of Array Is     ");
        for(int x:arr){
            System.out.print(x+ " ");
        }
        System.out.println("===========================");
        evenIndexElements(arr);
    }
}