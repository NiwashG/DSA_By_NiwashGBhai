package DoWhile;
import java.util.*;
public class Main1 {
    public static long factorial(long n){
        long fact=1;
      
        while(n>0){
            fact=fact*n;
            n--;
        }
    return fact;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        char  choice;
        do {  
        
            System.out.println("Enter the vlues of n for finding factorial  ");
            long n=sc.nextInt();
            System.out.println( n+"!=  "+factorial(n));
            System.out.println("Enter Your choice for finding factroial press y or exit tgeis application press any thing ");
            
            choice=sc.next().charAt(0); 
            System.out.println(choice);
        }
        while(choice=='y');
        System.out.println("Loop is ended !");
    }
}



// WAJP to print factorial and ask user in
// end to press Y/n to continue or any
// other key to exit.
