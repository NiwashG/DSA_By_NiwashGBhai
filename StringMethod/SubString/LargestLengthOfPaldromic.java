package StringMethod.SubString;
public class LargestLengthOfPaldromic {
    public static int PrintLargestLengthOfString(String s1){
        int maxLength=0;
        for(int i=0;i<s1.length();i++){
        int oddSize=ExpandAroundCenter(s1,i,i);
        int eveSize=ExpandAroundCenter(s1,i,i+1);
        int max=oddSize>eveSize?oddSize:eveSize;
        if(max>maxLength){
            maxLength=max;
        }
        }
        return maxLength;
    }
    public static int ExpandAroundCenter(String s1,int star,int end){
        while(star>=0 && end<s1.length() && s1.charAt(star)==s1.charAt(end)){
            star--;
            end++;
        }
        return end-star-1;
    }
    public static void main(String[] args) {
       String s1="cdabcbabb";//abcba=5
       int r= PrintLargestLengthOfString(s1);
       System.out.println("Largest paldromic String of length is :"+r);

    }
}
