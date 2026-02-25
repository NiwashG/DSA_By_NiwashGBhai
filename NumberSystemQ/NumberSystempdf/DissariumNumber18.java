package NumberSystemQ.NumberSystempdf;

import java.util.Scanner;

public class DissariumNumber18 {
    public static int getLength(int n){
        int count=0;
        while(n>0){
            n=n/10;
            count++;
        }
        return count;
    }
     public static int getPow(int a,int b){
       if(b==0){
        return 1;
       }
       return a*getPow(a, b-1);
    }
    

    public static boolean isDissariumNumber18(int n){
        int num=n;
        int result=0;
        int r=getLength(num);
        while(n>0){
            int LastDigit=n%10;
            result=result+getPow(LastDigit,r--);
            n=n/10;
        }

        return result==num;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the n values of Range   ");
        int n=sc.nextInt();
        if(isDissariumNumber18(n)){
            System.out.println("Number is Dissarium Number");
        }
        else{
            System.out.println("Number is  not Dissarium Number");
        }
    }
}
