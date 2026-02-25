package Oops;

class InvalidAge extends Exception{
    InvalidAge(String msg){
        super(msg);
    }
}
 class test {
    static void chededAge(int age) throws  InvalidAge{
        if(age<15){
            throw new InvalidAge("Not tobe votes ");
        }
    }
 }
public class CustomException {
    public static void main(String[] args) {
        try{
            test.chededAge(15);
        }
        catch(InvalidAge e){
            System.out.println("Age nhii hua hai");
        }
    }
}
