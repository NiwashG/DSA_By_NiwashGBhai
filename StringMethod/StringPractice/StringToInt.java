package StringMethod.StringPractice;

public class StringToInt {
    public static int SumOfString(String s){
        int sum=0;
        for(int i=0;i<s.length();i++){
            sum=sum+s.charAt(i);
        }
        return sum;
    }
    public static int GetNumber(String s){
        int num=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            int digit=  c - '0';
            num=num*10+digit;
        }
        return num;

    }

    
    public static void main(String[] args) {
        String s="123";
        String s1="20";
        int r=GetNumber(s);
         int r2=GetNumber(s1);
        System.out.println(r+r2+"");

    }
}
