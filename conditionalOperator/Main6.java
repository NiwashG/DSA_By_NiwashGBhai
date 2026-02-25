// For a given year print true if it is a leap year or
// print false if it is not a leap year.

import java.util.Scanner;

public class Main6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the year for checking leap year");
        int y=sc.nextInt();
        String r=(y%4==0 && y%100!=0) || y%400==0?"Ture":"False";
        System.out.println(r);
    }
}
