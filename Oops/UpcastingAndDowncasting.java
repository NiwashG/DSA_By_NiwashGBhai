package Oops;

class Parent{
    void show(){
        System.out.println("Parent showing ");
    }
}
class Child extends Parent{
    void play(){
        System.out.println("child play");
    }
}
public class UpcastingAndDowncasting {
    public static void main(String[] args) {
        Parent p=new Child();
        p.show();//Upcasting


       // p.play();
    //    child c=(child)p;
    //    c.play();

    

    if (p instanceof Child) {
    Child c = (Child) p;
    c.play();
       }
    }
}
