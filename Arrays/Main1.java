package Arrays;

import java.util.Scanner;

// Print biggest element , smallest
// elements and their difference from the
// given array.
public class Main1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of Arraya ");
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        
        int max=Integer.MIN_VALUE;
        int smallest=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            if(max<=arr[i]){
                max=arr[i];
            }
            

        }
        for(int j=0;j<n;j++){
            if(smallest>=arr[j]){
                smallest=arr[j];
            }
        }

        // print
        System.out.println("Print the array");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }

        System.out.println("Maxium values :->   "+max);
        System.out.println("Minimun values :->   "+smallest);
        System.out.println("diffrenece b/w:->"+(max - smallest));

    }
}
