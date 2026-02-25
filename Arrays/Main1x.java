// finding largest and smallest number from arrays and then difference

package Arrays;

import java.util.Scanner;

public class Main1x {
    public static void main(String[] args) {
       Scanner sc =new Scanner(System.in);
       System.out.println("Enter the Arrays Size:->  "); 
       int n=sc.nextInt();
       int arr[]=new int[n];
       System.out.println("Enter the  elements of Arrays");
       for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
       }
       //print
        System.out.println(" the  elements of Arrays");
       for(int i=0;i<n;i++){
           System.out.print(arr[i]+" ");
       }
    }
}
