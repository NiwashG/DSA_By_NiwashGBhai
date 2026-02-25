package Arrays430cCLass;

public class Q5PrintAllEvenString {
    public static void PrintLengthOfAllStringQ4(String s[]){
            int count=0;
            for(String x: s){
                    if(x.length()%2==0){
                        count++;
                        System.out.println("Even charartor String is : "+x);
                    }
            }
            System.out.println("Total Number of even charactor of String is :"+count);
    }
    public static void main(String[] args) {
        String s[]={"niwash","Goldi","Gagan","Raju"};
        System.out.println("\nprint the elemets of String Arrays is:");
        for(String x:s){
            System.out.print(x+" ");
        }
        System.out.println("\n");
        PrintLengthOfAllStringQ4(s);
    }
}
