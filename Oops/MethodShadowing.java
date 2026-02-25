package Oops;
// Method shadowing tab hoti hai jab child class same static 
// method define kare jo parent class me ho, aur method call reference type ke basis par ho.
class Parent{
   static void show(){
    System.out.println("Parent class show() calling");
   }
}

class child extends Parent{
    static void show(){
    System.out.println("child class show() calling");
   }
}



public class MethodShadowing {
    public static void main(String[] args) {
        Parent p=new Parent();
        Parent pc=new child();
        child c=new child();
        p.show();
        pc.show();
        c.show();
    }
}

