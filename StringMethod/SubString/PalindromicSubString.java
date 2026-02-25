package StringMethod.SubString;

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class PalindromicSubString {
    public static void PrintPalindromicString(String s){
        Set<String> unique=new LinkedHashSet<>();
        for(int i=0;i<s.length();i++){
            ExpandAroundCenter(s,i,i,unique);
            ExpandAroundCenter(s,i,i+1,unique);
        }
        for(String x:unique){
            System.out.println(x);
        }

    }
    public static void ExpandAroundCenter(String s,int start,int end ,Set<String> unique){
            while (start>=0 && end<=s.length()-1 && s.charAt(start)==s.charAt(end)) {
                unique.add(s.substring(start,end+1));
                start--;
                end++;
            }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of String ");
        String s=sc.nextLine();
        PrintPalindromicString(s);
    }
}
