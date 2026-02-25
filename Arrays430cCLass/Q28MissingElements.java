package Arrays430cCLass;

public class Q28MissingElements {
    public static int Q28MissingElements(int []p){
        
        int n=p.length;
        int sum=0;
        for(int i:p){
            sum+=i;
        }
        return (n*(n+1))/2-sum;
    }
    public static void main(String[] args) {
        int arr[]={7, 4,3, 0, 5, 1, 6};
        int s=Q28MissingElements(arr);
        System.out.println("Missing number is :"+s);


    }
}
