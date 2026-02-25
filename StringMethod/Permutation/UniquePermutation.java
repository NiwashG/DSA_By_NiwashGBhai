package StringMethod.Permutation;
import java.util.LinkedHashSet;
import java.util.Scanner;

public class UniquePermutation {
   
    static LinkedHashSet<String > p=new LinkedHashSet<>();
    public static void Permutation(String s){
          PrintPermutation("",s);
    }
    public static void PrintPermutation(String Prefix,String Remaing){
        if(Remaing.length()==0){
            p.add(Prefix);
            
            return;

        }
        for(int i=0;i<Remaing.length();i++){
            char c=Remaing.charAt(i);
            String leftAndRight=Remaing.substring(0, i)+Remaing.substring( i+1);
            PrintPermutation(Prefix+c,leftAndRight);
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlues of s:  ");
        String s=sc.nextLine();
        System.out.println("********************************************");
        Permutation(s);
        System.out.println(p);
        System.out.println("Unique Strign by Permutation  : "+p.size());
    }
}
