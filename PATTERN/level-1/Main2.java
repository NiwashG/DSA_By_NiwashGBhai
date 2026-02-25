import java.util.Scanner;

public class Main2 {
    public static void Pattern(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print(i%2+" ");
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
// 0 0 0 0 0
// 1 1 1 1 1
// 0 0 0 0 0
// 1 1 1 1 1
