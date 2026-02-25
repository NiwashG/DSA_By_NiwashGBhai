package StringMethod.Permutation;

import java.util.ArrayList;
import java.util.Scanner;

public class CountPermutationLT {
    static int count=0;
    // static list<list<String>> l=new ArrayList<>();
    public static void Permutation(String s){
        PrintPermutation("",s);
    }
    public static void PrintPermutation(String Prefix,String Remaing){
        if(Remaing.length()==0){
           System.out.println(Prefix);
           count++;
           return;
        }
        for(int i=0;i<Remaing.length();i++){
            char c=Remaing.charAt(i);
            String leftAndRightString=Remaing.substring(0, i)+Remaing.substring(i+1);
            PrintPermutation(Prefix+c,leftAndRightString);
        }

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of s:  ");
        String s=sc.nextLine();
        System.out.println("********************************************");
        Permutation(s);
        System.out.println("Total Number of Permutation   :  "+count);
       
    }
}
