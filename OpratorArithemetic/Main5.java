// For the given three numbers. Swap 1st into 2nd
// nd into 3rd and 3rd into 1st
// number.
// a. With using fourth variable
// b. Without using fourth variable


package OpratorArithemetic;
import java.util.Scanner;
public class Main5 {
    public static void main(String[] args) {     //p1=60,p2=30,p3=10    p1=20 

        //
        Scanner sc=new Scanner(System.in);
        int p1=sc.nextInt();
        System.out.println("Enter the value p1 "+p1);
        int p2=sc.nextInt();
        System.out.println("Enter the value p1 "+p2);
        int p3=sc.nextInt();
        System.out.println("Enter the value p1 "+p3);
        // int p1=10;
        // int p2=20;
        // int p3=30;
        System.out.println("Before swaping vlues  p1="+p1+"p2="+p2+"p3="+p3);
       
        





        // using variable  p1=  p2=   p3=  temp=                         
        int temp=p1;
        p1=p2;
        p2=p3;
        p3=temp;

        System.out.println("After swaping vlues  p1= "+p1 +"p2= "+p2+"p3= "+p3);
        






    }
}
