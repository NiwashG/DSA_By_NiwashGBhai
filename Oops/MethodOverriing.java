package Oops;

// class a{
//     void show(){
//        System.out.println("nothing"); 
//     }
// }


// class b extends a{
//     void show(){
//        System.out.println("nothing b is there "); 
//     }
// }



// public class MethodOverriing {
//     public static void main(String[] args) {
//         b c=new b();
//         c.show();
//         c.show();
//     }
// }


class Parent {
    void show() {
        System.out.println("Parent class method");
    }
}

class Child extends Parent {
    @Override
    void show() {
        System.out.println("Child class method");
    }
}

public class MethodOverriing {
    public static void main(String[] args) {
        Child p = new Child();
        p.show();
    }
}

