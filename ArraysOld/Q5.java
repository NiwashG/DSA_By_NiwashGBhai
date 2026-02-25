package ArraysOld;
// WAJP for below requirements:
// Original array:   2    5  4   3   6
// resultant array: 360 144 180 240 120


import java.util.Scanner;
public class Q5 {
    public static int PrintCountString(int arr[]){
           int pro=1;
           for(int i=0;i<=arr.length-1;i++){
                pro=pro*arr[i];
           }
           return pro; 
    }
    public static void CopyArrays(int arr[]){
         int re=PrintCountString(arr);
         for(int i=0;i<=arr.length-1;i++){
                arr[i]=re/arr[i];
           }      
    }
   public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter the size of Arrays ");
    int n=sc.nextInt();
    sc.nextLine();
    int arr[]=new int[n];
    System.out.println("Enter the elements of Arrays ");
    for(int i=0;i<=arr.length-1;i++){
        arr[i]=sc.nextInt();
    }
    System.out.println("Print original arrays of  the elements of Arrays ");
    for(int i=0;i<=arr.length-1;i++){
       System.out.print(arr[i]+"   ");
    }
    System.out.println();
     CopyArrays(arr);
    System.out.println("Print resultant arrays of  the elements of Arrays ");
    for(int i=0;i<=arr.length-1;i++){
       System.out.print(arr[i]+"   ");
    }
  
    
  

   } 
}
