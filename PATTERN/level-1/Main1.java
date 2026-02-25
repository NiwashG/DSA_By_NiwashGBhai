import java.util.Scanner;

public class Main1 {
    public static void Pattern(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print(i+" ");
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



// Enter the vlue of n ;->
// 5
// 1 1 1 1 1
// 2 2 2 2 2
// 3 3 3 3 3
// 4 4 4 4 4
// 5 5 5 5 5