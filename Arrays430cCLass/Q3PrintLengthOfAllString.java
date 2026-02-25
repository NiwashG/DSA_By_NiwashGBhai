package Arrays430cCLass;

public class Q3PrintLengthOfAllString {
    public static void PrintLengthOfAllStringQ3(String s[]){
        for(String x:s){
            System.out.println("Length of  "+x+" is : "+x.length());
        }
    }
    public static void main(String[] args) {
        String s[]={"niwash","Goldi","Gagan","Raju"};
        System.out.println("\nprint the elemets of String Arrays is:");
        for(String x:s){
            System.out.print(x+" ");
        }
        System.out.println("\n");
        PrintLengthOfAllStringQ3(s);
    }
}
