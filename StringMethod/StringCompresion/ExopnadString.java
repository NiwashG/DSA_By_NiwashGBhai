

package StringMethod.StringCompresion;

import java.util.Scanner;

public class ExopnadString {
    public static String ExopnadString(String s){
        String res="";
        if(s==null || s.length()==0){
            return s;
        }
        if(s.length()%2!=0){
            return "Invalid String ";
        }
        for(int i=0;i<s.length();i+=2){
            char c=s.charAt(i);
            int count=s.charAt(i+1)-48;
            res=res+(c+"").repeat(count);
        }

      return res;
    }
    public static void main(String[] args) {
          Scanner sc=new Scanner(System.in);
          System.out.println("Enter the string is : ");
          String srt=sc.nextLine();
          String r=ExopnadString(srt);
          System.out.println("Decode String is : "+r);
    }
}





