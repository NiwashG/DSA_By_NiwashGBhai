package controlFlow;

import java.util.Scanner;



// WAP to take CP and SP and print %Profit
// or % Loss in the transaction.



public class Main8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the  cp   ");
        float cp=sc.nextFloat();
        System.out.println("Enter the  sp   ");
        float sp=sc.nextFloat();
        if(cp==sp){
            System.out.println("No Loss and no profit");
        }else if(cp>sp){
           float Loss=((cp-sp)*100)/cp;
           System.out.println("Loss %=   "+Loss);
        }else{
            float profit=((sp-cp)*100)/cp;
            System.out.println("Profit % =  "+profit);
        }

    }
}
