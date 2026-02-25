package StringMethod.SubString;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class PrintAllSubString2 {
    public static void PrintAllSubstring(String s){
       Set<String> unique=new LinkedHashSet<>();
       for(int i=0;i<s.length();i++){
        for(int j=i;j<s.length();j++){
            String c=s.substring(i, j+1);
             unique.add(c);
        }
       }
       for(String p:unique){
            System.out.println(p);
       }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String :-     ");
        String s=sc.nextLine();
        // String s="abc";//a,ab,abc,b,bc,c
        PrintAllSubstring(s);


    }
}
