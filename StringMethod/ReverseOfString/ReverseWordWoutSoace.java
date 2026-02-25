package StringMethod.ReverseOfString;

public class ReverseWordWoutSoace {
    public static String ReverseWordWoutSoace(String s){
        String temp="";
        String Word="";
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c!=' '){
                temp=c+temp;  
            }
            if((c==' ' || i==s.length()-1) && temp.length()>0 ){
                Word=Word+" "+temp;
                temp="";
            }
        }
        return Word.trim();
    }
    public static void main(String[] args) {
        String s="Niwash Kumar Raj Hiii                   jiiih";//hsawiN ramuK jaR iiiH hiiij
        String d=ReverseWordWoutSoace(s);
        System.out.println("Reverse String is :"+d);
    }
}
