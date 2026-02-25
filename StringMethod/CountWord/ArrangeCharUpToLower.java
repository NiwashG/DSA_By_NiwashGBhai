package StringMethod.CountWord;

import java.util.Scanner;

public class ArrangeCharUpToLower {
    public static String ArrangeCharUpToLower(String s){
        String res="";
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c>='A' && c<='Z'){
                res=c +res;
            }
            else{
                res=res+c;
            }
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string  for Arranging the Letter");
        String s=sc.nextLine();
        String str= ArrangeCharUpToLower(s);
        System.out.println(str);
    }
}
