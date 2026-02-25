
// For the given CP and SP. Calculate %Profit. 
// CP=120;
// SP=160;
package OpratorArithemetic;

import java.util.Scanner;

public class Main6 {
    public static void main(String[] args) {
        
    
   Scanner sc=new Scanner(System.in);
   int cp=sc.nextInt();
   int sp=sc.nextInt();

   int Profit=((sp-cp)*100)/cp;
   System.out.println("Profit%=  "+ Profit);
   
   
    }

}
