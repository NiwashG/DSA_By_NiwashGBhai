package While2;
import java.util.Scanner;
public class Main3 {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in) ;
       System.out.println("Enter the vlues of n:-> "); 
       int n=sc.nextInt();
       System.out.println("Enter the vlues of i:-> ");
       int i=sc.nextInt();
       int sum=0;
       while(i<=n){
          if(i%2!=0){
            sum=sum+i;
          }
          i++;
       }
       System.out.println("sum odd:->   "+sum);//1,3,5,7,9
    }
}
