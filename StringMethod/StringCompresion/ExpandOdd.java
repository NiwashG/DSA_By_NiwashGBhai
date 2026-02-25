
package StringMethod.StringCompresion;

import java.util.Scanner;

public class ExpandOdd {
    public static String StringCompresiion(String s){
        String res="";
        if(s==null || s.length()==0){
            return s;
        }
        
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            int count=0,num=0;
            for(int j=i+1;j<s.length() && s.charAt(j)>=48 && s.charAt(j)<57 ;j++){
                count++;
                num=10*num+s.charAt(j)-48;
               
            }
            res=res+(c+"").repeat(num);
            i+=count;

        }
       return res;
    }
    public static void main(String[] args) {
          Scanner sc=new Scanner(System.in);
          System.out.println("Enter the string is : ");
          String srt=sc.nextLine();
          String r=StringCompresiion(srt);
          System.out.println(r);
    }
}
