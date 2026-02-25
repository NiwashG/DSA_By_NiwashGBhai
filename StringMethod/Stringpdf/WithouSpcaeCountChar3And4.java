package StringMethod.Stringpdf;

import java.util.Scanner;

public class WithouSpcaeCountChar3And4 {
    public static int WithouSpcaeCountChar(String c){
        int count=0;
        for(int i=0;i<c.length();i++){
            char x=c.charAt(i);
            if(x==' '){
                continue;
            }
            else{
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of Strinng is :");
        String s=sc.nextLine();
        int r= WithouSpcaeCountChar(s);
        System.out.println("Total Number of charactor inside the string is   :->   "+r);
        
    }
}
