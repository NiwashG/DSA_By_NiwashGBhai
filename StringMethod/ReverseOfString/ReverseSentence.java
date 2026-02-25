package StringMethod.ReverseOfString;

import java.util.Scanner;

public class ReverseSentence {
    public static String ReverseSentence(String s){//hello java ->avaj olleh
        String rev="";
        for(int i=0;i<s.length();i++){
              rev=s.charAt(i)+rev;
        }
        return rev;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of s:  ");
        String s=sc.nextLine();
        System.out.println("********************************************");
        String Result=ReverseSentence(s);
        System.out.println("Reverse String   :->   "+Result);
    }
}
