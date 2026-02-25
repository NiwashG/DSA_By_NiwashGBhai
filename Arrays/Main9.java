package Arrays;


import java.util.Scanner;
// Max consecutive n in any array
// If n=7
// o/p: 2
public class Main9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of Arrays");
        int n=sc.nextInt();
        int arr[]=new int[n];
        int count=0;
        System.out.println("Enter the vlues of k=>   ");
        int k=sc.nextInt();

        System.out.println("Original Arrays ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            if(arr[i]==k){
                count+=1;
            }else{
                count=0;
            }
        }
  System.out.println(count);
    }
}
