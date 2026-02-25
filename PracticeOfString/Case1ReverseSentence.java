package PracticeOfString;

public class Case1ReverseSentence {
    public static String ReverseSentence1(String s){
        String rev="";
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            rev=c+rev;
        }
        return rev;
    }
    public static void main(String[] args) {
        String s="Niwash kumar";//ramuK hsawiN
        String reslut= ReverseSentence1(s);
        System.out.println("Reverse  Sentence is : "+reslut);

    }
}
