package StringMethod.ReverseOfString;
//case-1
public class ReversChara {
    public static void ReverseCharacter(String s){
        String s1="";
        // for(int i=s.length()-1;i>=0;i--){
        //      s1=s1+s.charAt(i);
        // }
        // System.out.println(s1);


        //method-2 Niwash ->hsawiN
        // for(char c:s.toCharArray()){
        //       s1=c+s1;
        // }
        // System.out.println(s1);

        //method-3 Niwash ->hsawiN
        for(int i=0;i<=s.length()-1;i++){
            s1=s.charAt(i)+s1;
        }
         System.out.println(s1);
    }
    public static void main(String[] args) {
        String str="Niwash kumar";
        ReverseCharacter(str);
        
    }
}
