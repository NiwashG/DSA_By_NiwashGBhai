package StringMethod.CountWord;

import java.util.Scanner;

public class CountWord3 {
    //very slow method to find the count word from sentences 
    public static void CountWord1(String s){
        String str1[]=s.trim().split("\s+");
        for(String p:str1){
            System.out.println(p);
        }
        System.out.println("Total number of Word:- "+str1.length);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the sentences  for counting the word");
        String s=sc.nextLine();
        CountWord1(s);
       
    }
}
