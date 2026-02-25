package NumberSystemQ.NumberSystempdf;

import java.util.ArrayList;
import java.util.Scanner;

public class PrintAllTheFactorAndCount {
    public static void PrintAllTheFactorAndCount(int n){
        ArrayList <Integer> l=new ArrayList<>();
        int count=0;
        if(n<0){
            System.out.println("Factor is not possible !....");
            return;
        }
        for(int i=1;i*i<=n;i++){
            if(n%i==0){
            int fact1=i;
            int fact2=n/i;
            if(fact1!=fact2){
                // System.out.print("factor of numberis :"+fact1+" "+fact2);
                l.add(fact1);
                l.add(fact2);
                count+=2;
            }
            else{
                l.add(fact1);
                count++;
            }
        }
        }
        System.out.println(l);
        System.out.println("Total number of factor:"+count);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n:  ");
        int n=sc.nextInt();
        PrintAllTheFactorAndCount(n);

    }
}
