package StringMethod.ArrangeInAscendingOrder;

public class ArrangeInAscendingOrder {
    public static void ArrangeInAscendingOrder(String s){
        String s1="";
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
           for(int j=1;j<s.length()-1;j++){
            char x=s.charAt(j);
            if(c>x){
                s1=s1+x;
            }
           
           }
        }
        System.out.println(s1);
    }

    public static void main(String[] args) {
        String s="baedebcd";//abbcddee
        ArrangeInAscendingOrder(s);
    }
}
