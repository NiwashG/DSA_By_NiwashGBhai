package NumberSystem;

import java.util.Scanner;

public class Main6 {
    public static boolean isPrime(int n){
        
        for(int i=2;i<n;i++){
            if(n%i==0){
               return false;
                
            }
          
        }
       return true;
        
    }
   public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the vlues of start values     ");
    int start=sc.nextInt();
     System.out.println("Enter the vlues of end values     ");
    int end=sc.nextInt();
    int coount=0;
    for(int i=start;i<=end;i++){
        if(isPrime(i)){
             System.out.println("Given number is prime    "+i);
             coount++;

        }
    }
    System.out.println("total  number  "+coount);

   }
}
//   WAJP to print and count all the Prime numbers
// up to a given range.
