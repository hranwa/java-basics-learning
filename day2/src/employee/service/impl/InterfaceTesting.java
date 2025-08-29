package employee.service.impl;

public class InterfaceTesting {
    public static void main(String[] args) {

    }
}

interface A {
    void method1();
    void method3();
}

interface B {
    void method2();
    void method3();
}

interface C extends A,B {

}
class D implements C {

    @Override
    public void method1() {

    }

    @Override
    public void method2() {

    }

    @Override
    public void method3() {

    }
}

abstract class X {
    void m1() {
        System.out.println("m1 X");
    }
}

abstract class Y {
    void m1() {
        System.out.println("m1 Y");
    }
}

/*
class Z extends X,Y {
    i
}*/

// miltple inheritance now allowed - but multiple interface can be implemented
// multilevel is allowd