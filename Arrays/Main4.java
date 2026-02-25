package Arrays;

import java.util.Scanner;
// WAJP for below requirements:
// Original array:
// resultant array:
// 2 5 4 3 6
// 18 15 16 17 14
public class Main4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of Arrays");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the element of array :->   ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int total=0;
        for(int i=0;i<n;i++){
            total+=arr[i];
        }
        for(int i=0;i<n;i++){
             arr[i]=total-arr[i];
        }
        System.out.println("Resultant Arrays");
        for(int i=0;i<n;i++){
                System.out.print(arr[i]+"  ");
        }

    }
}
