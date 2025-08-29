public class Main {
    public static void main(String[] args) {
      // A a = new A();
    }
}

interface I {

    default void show1(){
        System.out.println("A display");
    }

    String show2();
}

abstract class A {

    public A(){

    }
    public void display(){
        System.out.println("A display");
    }

    public abstract  String display2();
}