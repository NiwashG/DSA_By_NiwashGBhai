package WhileFunctionIII;
import java.util.*;
public class Main13 {
    public static void PrintLeftToRight(int n){
        int rem=0;
        String s1=""+n;
        int i=0;
        while(s1.length()>i){
            System.out.println(s1.charAt(i));
            i++;  
        }       
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n :->  ");
        int n=sc.nextInt();
        PrintLeftToRight(n);
    }
}
