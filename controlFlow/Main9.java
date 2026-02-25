package controlFlow;

import java.util.Scanner;

// WAP to take total shopping price and provide
// discounted price as per below condition
// 40% discount if price>=10000
// 30% discount if price>=6000
// 20% discount if price>=3000
// 8% discount if price>=1
public class Main9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the total shoping  prices ");
        double price=sc.nextInt();
        double discount=0;
        if(price>=0){
            if(price>=10000){
                 discount=price*40/100;
            }else if(price>=6000){
                 discount=price*30/100;
            }
            else if(price>=3000){
                 discount=price*20/100;
            }
            else{
                 discount=price*8/100;
            }

            double amountToPay=price-discount;
            System.out.println("final discount :->"+discount);
            System.out.println("final prices:->"+amountToPay);

        }else{
            System.out.println("No any discount ");
        }
    }
}
