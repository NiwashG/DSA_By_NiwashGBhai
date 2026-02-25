import java.util.Scanner;

public class Main4 {
    public static void Pattern(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print(j%2+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the vlue of n ;->   ");
        int n=sc.nextInt();
        Pattern(n);

    }
}
