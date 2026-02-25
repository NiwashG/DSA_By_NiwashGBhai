package StringMethod.ReverseOfString;

public class ReverseWordinSquence {
    public static String ReverseWordinSquence(String s){
        String temp="";//H
        String Word="";
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c!=' '){
                temp=temp+c;
            }
            if((c==' ' || i==s.length()-1) && temp.length()>0){
                Word=" "+temp+Word;
                temp="";
            }
        }
        return Word.trim();

    }
    public static void main(String[] args) {
        String s="How Are you";//you Are How
        String d=ReverseWordinSquence(s);
        System.out.println("Reverse of each word without reverse word:"+d);
    }
}
