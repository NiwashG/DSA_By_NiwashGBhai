package StringMethod.SubString;

public class LargestSubStringWithoutRepeatation {
    public static String LargestSubStringWithoutRepeatation(String s){
        int maxLen=0;
        int arrOfIndex[]=new int[128];
        for(int i=0;i<arrOfIndex.length;i++){
            arrOfIndex[i]=-1;
        }
        int start=0, right=0 ,left=0;
        for(right=0;right<arrOfIndex.length;right++){

            char c=s.charAt(start);

            if(arrOfIndex[c]>=start){
                start=arrOfIndex[c]+1;
            }
            arrOfIndex[c]=right;

            int tempLength=right-start+1;
            if(tempLength>maxLen){
                maxLen=tempLength;
                left=start;
            }

            
        }
        return s.substring(left,left+maxLen);

    }
    public static void main(String[] args) {
        String s="abcbadbceba";
        String r=LargestSubStringWithoutRepeatation(s);
        System.out.println("Largest SubString Without Repeatation        :-"+r);
    }
}
