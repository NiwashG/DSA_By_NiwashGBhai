package StringMethod.Stringpdf;

import java.util.Scanner;

public class NumericChar2 {
    public static void NumericChar(String s){
        String s1="";
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c>=48 && c<=57){
                s1=s1+(c-48);
            }
        }
        System.out.println("Numeric chareactor insde the String "+s1);

        
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of Strinng is :");
        String s=sc.nextLine();
        NumericChar(s);
    }
}
