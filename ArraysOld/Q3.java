package ArraysOld;
// For the given array of Strings, print the largest
// string.

import java.util.Scanner;
public class Q3 {
    public static String PrintCountString(String arr[]){
       
        String largestString=arr[0];
        for(String s:arr){
            
           if(s.length()>=largestString.length()){
                 largestString=s;
           }
        }
         return largestString;  
    }
   public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter the size of Arrays ");
    int n=sc.nextInt();
    sc.nextLine();
    String arr[]=new String[n];

    System.out.println("Enter the elements of Arrays ");
    for(int i=0;i<=arr.length-1;i++){
        arr[i]=sc.nextLine();
    }

    System.out.println("Print the elements of Arrays ");
    for(int i=0;i<=arr.length-1;i++){
       System.out.print(arr[i]+"   ");
    }

    System.out.println();
    String nam=PrintCountString(arr);
    System.out.println("Largest String from arrays   : "+nam);

   } 
}
