package StringMethod.SortingOfCharacter;

import java.util.Scanner;

public class SortCharactor {
    public static String  SortCharactor1(String s){
            int freq[]=new int[26];
            for(int i=0;i<s.length();i++){
                char c=s.charAt(i);
                freq[c-97]++;
            }
            String str="";
            for(int i=0;i<freq.length;i++){
                while (freq[i]>0) {
                    str=str+(char)(i+97);
                freq[i]--;    
                }
            }
            return str;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String for sorting :  ");
        String s=sc.nextLine();
        String x=SortCharactor1(s);
        System.out.println("Sorted charactor are :   "+x);
    }
}
