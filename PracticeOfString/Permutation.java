package PracticeOfString;

public class Permutation {
    public static void permutation(String s){
        PrintPermutation("",s);
    }
    public static void PrintPermutation(String prefix,String Remaing){
        if(Remaing.length()==0){
            System.out.println(prefix);
            return;
        }
        for(int i=0;i<Remaing.length();i++){
            char c=Remaing.charAt(i);
            String left=Remaing.substring(0, i)+Remaing.substring(i+1);
            PrintPermutation(prefix+c,left);
        }

    }

    public static void main(String[] args) {
        String s="abc";
        permutation(s);
        
    }
}
