package StringMethod.Permutation;
public class Permutation { 
    //helper method for user interface  
    public static void Permutation(String s){
          PrintPermutation("",s);     
    }
    public static void PrintPermutation(String prefix,String remaining){
          if(remaining.length()==0){
            System.out.println(prefix);
            return;
          }
          for(int i=0;i<remaining.length();i++){
            char c=remaining.charAt(i);
            String LeftRemaingString=remaining.substring(0, i)+remaining.substring(i+1);
            PrintPermutation(prefix+c,LeftRemaingString);
          }
    }
    public static void main(String[] args) {
        String s="aba";
        Permutation(s);
    }
}
