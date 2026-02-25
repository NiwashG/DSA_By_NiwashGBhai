package ExceptionalHandling;

public class ExceptionFinally {
    public static void ExceptionFinally(){
        int a=2, b=0;
        try{
            int result=a/b;
            System.out.println(result);
        }
        catch( ArithmeticException e){
            System.out.println("Error Occures ........................");
        }
        finally{
            System.out.println("Niwash  raj");
        }
    }
    public static void main(String[] args) {
        ExceptionFinally();
    }
}
