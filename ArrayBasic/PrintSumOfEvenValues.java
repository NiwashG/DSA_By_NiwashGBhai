package ArrayBasic;

import java.util.Scanner;

public class PrintSumOfEvenValues {
    public static int PrintSumOfEvenValues1(int arr[]){
        int sum=0;
        for(int i=0;i<arr.length;i++ ){
            if(arr[i]%2==0){
                sum+=arr[i];
            }
        }
        return sum;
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
        System.out.println("\n===========================");//6388737123
        int r=PrintSumOfEvenValues1(arr);
        System.out.println("Sum of even Number of elemets present in arrays  :   "+r);
    }
}
