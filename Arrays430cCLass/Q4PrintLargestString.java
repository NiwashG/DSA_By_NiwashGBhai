package Arrays430cCLass;
public class Q4PrintLargestString {
    public static void PrintLengthOfAllStringQ4(String s[]){
        String largest=s[0];
        int maxLength=s[0].length();
        for(int i=0;i<s.length;i++){
            if(maxLength<s[i].length()){
                maxLength=s[i].length();
                largest=s[i];
                
            }
        } 
        System.out.println("Maxmium length is : "+maxLength);
        System.out.println("Largest String is : "+largest);
    }
    public static void main(String[] args) {
        String s[]={"niwashkusjgadyjgydsdsdd","Goldi","GagankumarGoldijkhsjdusgdusg","Raju"};
        System.out.println("\nprint the elemets of String Arrays is:");
        for(String x:s){
            System.out.print(x+" ");
        }
        System.out.println("\n");
        PrintLengthOfAllStringQ4(s);
    }
}
