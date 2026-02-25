package Arrays430cCLass;

public class Q6SumExceptSum {
    public static int[]  SumQ6ExceptSum(int p[]){
           int sum=0;
           for(int x:p){
                sum=sum+x;
           }
           for(int i=0;i<p.length;i++){
                p[i]=sum-p[i];
           }
           return p;
    }
    public static void main(String[] args) {
        int  s[]={1,2,1,0,2};
        System.out.println("\nprint the elemets of String Arrays is:");
        for(int x:s){
            System.out.print(x+" ");
        }
        System.out.println("\n");
        System.out.println("\nResultant Arrays is : ");
        int []l=SumQ6ExceptSum(s);
        for(int x:l){
            System.out.print(x+" ");
        }
        
    }
}
