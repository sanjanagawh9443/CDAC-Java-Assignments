

package model;

public class TestInterface implements MyInterface {

    @Override
    public void m1() {
        System.out.println("m1 is executed");
    }

    @Override
    public int m2(int x) {
        return x + 10;
    }

    public static void main(String[] args) {
        TestInterface obj = new TestInterface();
        
        obj.m1();      // Implementing class ka method
        obj.m3();      // Interface ka default method
        MyInterface.m7(); // Interface ka static method
        
        System.out.println("Value of i: " + MyInterface.i);
    }
}
