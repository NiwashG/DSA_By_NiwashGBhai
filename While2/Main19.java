package While2;

import java.util.Scanner;

public class Main19 {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in) ;
       System.out.println("Enter the vlues of n:-> "); 
       int n=sc.nextInt();
       int i=1;
       int res=1;
       while(i<=n){//6=>6,5,4,3,2,1 II 1,2,3,4,5,6
          res*=i;
          i++;
       }
       System.out.println(res);
    }
}
