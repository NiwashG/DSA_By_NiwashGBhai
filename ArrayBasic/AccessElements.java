package ArrayBasic;
import java.util.Scanner;
public class AccessElements {
    public static void AccessElements1(int p[]){
         for(int i=1;i<=p.length-1;i+=2){
              System.out.print(p[i]+ " ");
         }  
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // System.out.println("Enter the size Of Arrays :-  ");
        // int n=sc.nextInt();
        // int [] arr=new int[n];
        int [] arr1=new int[]{1,2,3,5,6,7,8};
        System.out.println("Arrays inside the elemets is :-  ");
        for(int x:arr1){
            System.out.print(x+" ");
        }
        System.out.println("+++++++++++++++++++++++++");
        System.out.println("evene place ");
        // int [] arr2={2,3,5,8,9,0,5,4};
        AccessElements1(arr1);
       
    }
}
// Access all even index elements from array.
