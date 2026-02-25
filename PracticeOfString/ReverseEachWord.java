package PracticeOfString;

public class ReverseEachWord {
    public static String ReverseEachWord1(String s){
        String temp="",rev="";
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c!=' '){
                temp=c+temp;
            }
            if(c==' ' || i==s.length()-1){
                rev=rev+" "+temp;
                temp="";
            }
        }
        return rev;
    }
    public static void main(String[] args) {
        String s="Niwash Kumar";//hsawiN  ramuK
        String result=ReverseEachWord1(s);
        System.out.println("Reverse Each Word  : "+result);
    }
}
