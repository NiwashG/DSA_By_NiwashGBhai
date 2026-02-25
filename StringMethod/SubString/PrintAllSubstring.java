package StringMethod.SubString;
public class PrintAllSubstring {
    public static void PrintAllSubstring(String s){
        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){
                System.out.println(s.substring(i,j+1));
            }
        }
    }
    public static void main(String[] args) {
        String s="abc";//a,ab,abc,b,bc,c
        PrintAllSubstring(s);


    }
}
