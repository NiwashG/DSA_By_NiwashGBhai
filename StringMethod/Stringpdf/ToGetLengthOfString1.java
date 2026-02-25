package StringMethod.Stringpdf;

import java.util.Scanner;

public class ToGetLengthOfString1 {
    public static void ToGetLengthOfString1(String s){
        int i=0;
        int count=0;
        while (true) {
            s.charAt(i);
            count++;
            i++;
        }

        // System.out.print("lengthe of String :"+count);

        
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String For finding Length");
        String s=sc.nextLine();
    }
}
