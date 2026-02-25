package PracticeOfString;

public class ReverseEachWordSequence {
    public static String ReverseEachWordSequence1(String s){
        String temp="";
        String rev="";
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c!=' '){
                temp=temp+c;
            }
            if(c==' ' || i==s.length()-1){
                rev=temp+" "+rev;
                temp="";
            }
        }
        return rev;
    }
    public static void main(String[] args) {
        String  s="Niwash Kumar";//Kumar Niwash
        String result=ReverseEachWordSequence1(s);
        System.out.println("Reverse Each Word Sequence  : "+result);
    }
}
