// WAJP to swap two numbers.
// a. With using a third variable
// b. Without using third variable

package OpratorArithemetic;
import java.util.*;
public class Main4 {
    public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
      //p1=10   p2=20  p1=30 p2=10 
     int p1=sc.nextInt();
     System.out.println("Enter the values of 1st number P1 "+p1);
     int p2=sc.nextInt();
     System.out.println("Enter the values of 2nd number p2 "+p2);

    //  p1=p1+p2;
    //  p2=p1-p2;
    //  p1=p1-p2;  
    int temp=p1;  //p1=10   p2=20   temp=p1
        p1=p2;
        p2=temp;

     System.out.println("P1 values is "+p1);
     System.out.println("P2 values is "+p2);





    }
}
