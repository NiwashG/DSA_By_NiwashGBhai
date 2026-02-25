package StringMethod.ReverseOfString;

import java.util.Scanner;

public class ReveWordChar {
    public static String RevWordChar(String s){//Niwash kumar Raj  ->hsawiN ramuK jar
        String rev="";
        String temp="";
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c!=' '){
               temp=c+temp;
            }
            if(c==' ' || i==s.length()-1){
                rev=rev +" "+temp;
                temp="";
            }
            
        }
       
        return rev;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of s:  ");
        String s=sc.nextLine();
        System.out.println("********************************************");
        String Result=RevWordChar(s);
        System.out.println("Reverse String   :->   "+Result);
    }
}


// Enter the vlues of s:  
// niwash kumar raj goldi
// ********************************************
// Reverse String   :->    hsawin ramuk jar idlog
