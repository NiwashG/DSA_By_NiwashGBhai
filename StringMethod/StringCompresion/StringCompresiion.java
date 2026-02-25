package StringMethod.StringCompresion;

import java.util.Scanner;

public class StringCompresiion {
    public static String StringCompresiion(String s){
        String res="";
        if(s==null || s.length()==0){
            return s;
        }
        else if(s.length()==1){
            return s+1;
        }
        int count =1;
        for(int i=1;i<s.length();i++){
            if(s.charAt(i-1)==s.charAt(i)){
                count++;
            }else{
                res=res+s.charAt(i-1)+count;
                count=1;
            }
        }
        return res+s.charAt(s.length()-1)+count;
    }
    public static void main(String[] args) {
          Scanner sc=new Scanner(System.in);
          System.out.println("Enter the string is : ");
          String srt=sc.nextLine();
          String r=StringCompresiion(srt);
          System.out.println(r);
    }
}
