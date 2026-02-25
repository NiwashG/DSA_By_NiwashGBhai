package StringMethod.ReverseOfString;

import java.util.Scanner;

public class RevWordByPlace {
    public static String RevWordByPlace(String s){
        String rev="";
        String temp="";
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c!=' '){
                temp=temp+c;
            }
            if(c==' ' || i==s.length()-1){
                rev=temp+" "+rev;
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
        String Result=RevWordByPlace(s);
        System.out.println("Reverse String   :->   "+Result);
    
    }
}

// Enter the vlues of s:  
// Niwash Kumar Goldi Raj
// ********************************************
// Reverse String   :->   Raj Goldi Kumar Niwash
