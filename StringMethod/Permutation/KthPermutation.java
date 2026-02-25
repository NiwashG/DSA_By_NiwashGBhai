package StringMethod.Permutation;
import java.util.Scanner;
public class KthPermutation {
    static int count=0;
    public static void Permutation(String s,int k){
         PrintPermutation("",s,k);
    }
    public static void PrintPermutation(String Prefix,String remaing,int k){
         if(remaing.length()==0){
            count++;
            if(count==k){
                System.out.println(Prefix);
            }
            return;
         }
         for(int i=0;i<remaing.length();i++){
            char c=remaing.charAt(i);
            String LeftStringAndRight=remaing.substring(0,i)+remaing.substring(i+1);
            PrintPermutation(Prefix+c,LeftStringAndRight,k);
         }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String in s:  ");
        String s=sc.nextLine();
        System.out.println("Enter the vlues of k:  ");
        int k=sc.nextInt();
        System.out.println("********************************************");
        Permutation(s,k);
    }
}
