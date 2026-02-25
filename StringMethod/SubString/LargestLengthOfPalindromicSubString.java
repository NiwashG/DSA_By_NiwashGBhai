package StringMethod.SubString;

public class LargestLengthOfPalindromicSubString {
    public static String LargestLengthOfPalindromicSubString(String s){
        int maxLength=0;
        int star=0;
        int end=0;
        for(int i=0;i<s.length();i++){
                int eveSize=ExpandAroundCenter(s,i,i+1);
                int oddSize=ExpandAroundCenter(s,i,i);
                int max=eveSize>oddSize?eveSize:oddSize;
                if(max>maxLength){
                    maxLength=max;
                    star=i-(max-1)/2;
                    end=i+max/2;
                }
        }
        return s.substring(star, end+1);
    }
    public static int ExpandAroundCenter(String s,int start,int end){
        while(start>=0 && end<s.length() && s.charAt(start)==s.charAt(end)){
                start--;
                end++;
        }
        return end-start-1;
    }
    public static void main(String[] args) {
        String s1="cdabcbabb";//abcba=5
        String result=LargestLengthOfPalindromicSubString(s1);
        System.out.println("Largest Length Of Palindromic SubString:-   "+result);
    }
}
