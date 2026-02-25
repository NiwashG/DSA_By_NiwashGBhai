package Oops;

class a{
    void show(int a){
        System.out.println("a Methos show( somthinf hofa)");
    }
    void show(int a,int b){
        System.out.println("a Methos show(jshjsg,jsgusg)  2");
    }
     void show(){
        System.out.println("a Methos show()");
    }
}
public class MethodOverloading {
    public static void main(String[] args) {
        a b=new a();
        b.show();
    }
}
