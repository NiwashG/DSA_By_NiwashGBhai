package Arrays;
// WAJP for below requirements:
// Original array:
// resultant array:

import java.util.Scanner;

// 2 5 4 3 6

// 360 144 180 240 120
public class Main5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of Arrays");
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int product=1;
        for(int i=0;i<n;i++){
            product=product*arr[i];
        }
        for(int i=0;i<n;i++){
            arr[i]=product/arr[i];
        }
        System.out.println("Resultant of Arrays");
         for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }

    }
}
