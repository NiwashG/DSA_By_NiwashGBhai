package ProjectBasedOnNumberSysytem;

public class Factorial {
    public static double Factorial(double n){
        if(n==0 || n==1){
            return n;
        }
        return n*Factorial(n-1);
    }
}
