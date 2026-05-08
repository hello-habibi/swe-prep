package pracsrc;


class A
{
    static int i = 10;

    static void method()
    {
        System.out.println("Static Method");
    }
}

class B extends A
{
    void show() {
        System.out.println(i);
    }
}


public class BrainStorming {
    public static void main(String[] args) {
        B.method();       //Calling inherited static method
        B b = new B();
        b.show();
    }
}
