package StringMethod.CountWord;

import java.util.Scanner;

public class CountWord {
    public static int CountWord1(String s){
        int count=0;
        for(int i=0;i<s.length();i++){
           char c=s.charAt(i);
           if(i==0 && c!=' ' || c!=' ' && s.charAt(i-1)==' ' ){
            count++;
           }

        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the sentences  for counting the word");
        String s=sc.nextLine();
        int res= CountWord1(s);
        System.out.println("Total Number Of String :   "+res);
    }
}
