package Oops;

public class VariableShadowing {
   
    int x = 10;   // instance variable

    void show() {
        int x = 20;   // local variable (shadowing)
        System.out.println(x);
    }

    public static void main(String[] args) {
        VariableShadowing t = new VariableShadowing();
        t.show();
    }


}
