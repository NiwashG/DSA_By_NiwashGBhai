package ArraysOld;
import java.util.Scanner;
public class Q2 {
    public static void PrintCountString(String arr[]){
        int count=0;
        for(String s:arr){
           if(s.length()%2==0){
            System.out.println("Even no of character of String "+s+" Is  "+s.length());
            count++;
           }
        }
            System.out.println("The number of String "+count);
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
    PrintCountString(arr);

   } 
}
// For the given array of Strings, print and count
// all the Strings which has even number of
// characters.
