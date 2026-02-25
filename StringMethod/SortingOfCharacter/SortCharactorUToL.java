package StringMethod.SortingOfCharacter;

import java.util.Scanner;

public class SortCharactorUToL {
    public static String SortCharactorUToL(String s){
        int [] freqU=new int[26];
        int [] freqL=new int[26];
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c>='A'  && c<='Z'){
                freqU[c-65]++;
            }
            else{
                freqL[c-97]++;
            }
        }
        String str="";
        for(int i=0;i<26;i++){
            while (freqU[i]>0) {
                str=str+(char)(i+65);
                freqU[i]--;
            }
        }
        for(int i=0;i<26;i++){
            while (freqL[i]>0) {
                str=str+(char)(i+97);
                freqL[i]--;
            }
        }
        return str;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String for sorting :  ");
        String s=sc.nextLine();
        String x=SortCharactorUToL(s);
        System.out.println("Sorted charactor are :   "+x);
    }
}
