package StringMethod.StringPractice;
public class CountNumericCharactor {
    public static void CountNumericCharactor(String s){
        int count=0;
        int arr[]={0,1,2,3,4,5,6,7,8,9};
        for(int i=0;i<s.length();i++){
            for(int j=0;j<arr.length;j++){
                if(arr[j]==s.charAt(i)){
                     count++;
                }
            }
        }
        System.out.println("Numeric charactor is :"+count);
    }
    public static void main(String[] args) {
        String s="j3k9jd8d7d7d78d";
        CountNumericCharactor(s);
    }
}

// WAJP to take a String input and count all numeric characters in the String.
