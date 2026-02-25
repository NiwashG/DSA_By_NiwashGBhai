// Max consecutive 1 in any array
// 6 1 1 1 7 7 1 1 1 1
// O/p: 4
package ArraysOld;
import java.util.Scanner;
public class Q8 {
    public static int PrintCountString(int arr[]){
           int count=0;
           int MaxCount=0;
           for(int i=0;i<=arr.length-1;i++){
               if(arr[i]==1){
                  count++;
               }else if(arr[i]!=1){
                   if(MaxCount<count){
                     MaxCount=count;
                   }
                   count=0;
               }
           }
           return MaxCount; 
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
    int res=PrintCountString(arr);
    System.out.println("Maximum numver 1 in conjuctive "+res);
   

   } 
}