package Arrays;

import java.util.Scanner;

// Max consecutive 1 in any array
// O/p: 4
// 6 1 1 1 7 7 1 1 1 1
public class Main8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Size of Arrays");
        int n=sc.nextInt();
        int arr[]=new int[n];
        int count=0;
        System.out.println("Original arrays");
        for(int i=0;i<n;i++){
             arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            if(arr[i]==1){
                count+=1;
            }else{
                count=0;
            }
        }
        System.out.println("Max consecutive 1:->      "+count);

    }
}
