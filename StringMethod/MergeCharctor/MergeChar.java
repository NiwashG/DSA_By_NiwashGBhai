package StringMethod.MergeCharctor;

public class MergeChar {
    public static String MergeChar1(String s1,String s2){
        String res="";
        int i=0;
        while (i<s1.length() && i<s2.length()) {
            res=res+s1.charAt(i)+s2.charAt(i);
            i++;
        }
        res=res+s1.substring(i)+s2.substring(i);
        return res;
    }
    public static void main(String[] args) {
        String s2="abcdef";
        String s1="xyg";
        String str=MergeChar1(s1,s2);
        System.out.println("String in zigZag manner  :"+str);//axbycgdef

    }
}
