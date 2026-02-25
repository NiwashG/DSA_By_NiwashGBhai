package StringMethod.SubString;

import java.util.Scanner;

public class WithOutRepeatingSubString {
    public static int LengtghOfWithOutRepeatingSubString(String s){
           int maxLen=0;
           int arrOfIndex[]=new int[128];
           for(int i=0;i<arrOfIndex.length;i++){
             arrOfIndex[i]=-1;
           }
           int left=0;
           for(int right=0;right<s.length();right++){
              char c=s.charAt(right);
              if(arrOfIndex[c]>=left){
                   left=arrOfIndex[c]+1;
              }
              arrOfIndex[c]=right;
              int tempLength=right-left+1;
              if(tempLength>maxLen){
                maxLen=tempLength;
              }

           }
           return maxLen;
    }
    public static void main(String[] args) {
        // String s="abcbda";//4
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Values of String :-  ");
        String s=sc.nextLine();

        int r=LengtghOfWithOutRepeatingSubString(s);
        System.out.println("Maxlength of SubString without repeatation   :"+r);
    }
}
