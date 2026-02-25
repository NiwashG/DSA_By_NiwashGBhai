package NumberSystemQ;

import java.util.ArrayList;
import java.util.Scanner;

public class Factor {
    public static void Factor(int n){
        ArrayList<Integer> al=new ArrayList<>();
        int count=0;
        if(n<0){
            System.out.println("Please enter the valid number which is greater thean 0!....");
            return;
        }
        for(int i=1;i*i<=n;i++){
           if(n%i==0){
            int fact1=i;
            int fact2=n/i;
               if(fact1!=fact2){
                   al.add(fact1);
                   al.add(fact2);
                   count+=2;
               }else{
                  al.add(fact1);
                  count++;
               }
           }
        }
        System.out.println(al);
        System.out.println("Total number of factor:"+count);
       
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value so n for finding factor:  ");
        int n=sc.nextInt();
        Factor(n);
    }
}
