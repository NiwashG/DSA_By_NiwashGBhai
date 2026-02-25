

// For the given CP and SP. Calculate %Loss.
// CP=120;
// SP=90;
package OpratorArithemetic;

import java.util.Scanner;

public class Main7 {
    public static void main(String[] args) {
   Scanner sc=new Scanner(System.in);
   int cp=sc.nextInt();
   int sp=sc.nextInt();

   int loss=((cp-sp)*100)/cp;
   System.out.println("loss%=  "+ loss);
    }
}
