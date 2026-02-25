package Oops;

abstract class Parent{
    abstract void sound();
    void sleep(){
        System.out.println("Without abstract word normal method");
    }
}

class Dog extends Parent{
    void sound(){
        System.out.println("Dogs Bark");
    }
}
public class AbstractionMethod {
    public static void main(String[] args) {
        // Parent p=new Dog();
        // p.sleep();
        Dog d=new Dog();
        // d.sound();
        d.sound();
        d.sleep();
            
        
    }
}
