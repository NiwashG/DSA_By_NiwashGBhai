package StringMethod.Permutation;

public class NthPermutation {
    static int count = 0;
    public static void Permutation(String s,int k){
         count=0;
         PrintPermutation("",s,k);

    }
    public static void PrintPermutation(String prefix ,String remaing ,int k){
       
        if(remaing.length()==0){
            // System.out.println(prefix);
            count++;
            if(count==k)
                System.out.println("Nth String "+prefix);
            return;
        }
        for(int i=0;i<remaing.length();i++){
             char c=remaing.charAt(i);
             String leftRemaingString=remaing.substring(0, i)+remaing.substring(i+1);
             PrintPermutation(prefix+c, leftRemaingString,k);
        }
       
    }
    public static void main(String[] args) {
        String s="abc";//abc,acb,bac,bca,cab,cba
        int x=4;
       
       Permutation(s,x);
    }
}
