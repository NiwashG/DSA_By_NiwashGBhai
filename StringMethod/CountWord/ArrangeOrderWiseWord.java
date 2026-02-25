package StringMethod.CountWord;

import java.util.Scanner;

public class ArrangeOrderWiseWord {
    public static String ArrangeOrderWiseWord(String s ){
        String UPCase="",LowCase="";
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c>=65 && c<=90){
                UPCase=UPCase+c;
            }else{
                LowCase=LowCase+c;
            }
        }
        return UPCase+LowCase;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string  for Arranging the Letter");
        String s=sc.nextLine();
        String str= ArrangeOrderWiseWord(s);
        System.out.println(str);
    }
}
