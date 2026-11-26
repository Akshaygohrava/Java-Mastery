
public class Main {
    public static void main(String[] args) {
        Parent p = new Child();
        p.greet();        // prints "Parent greet"  ← reference type decides
        Child.greet();    // prints "Child greet"
        Parent.greet();   // prints "Parent greet"
    }
}

class Parent {
    static void greet() { System.out.println("Parent greet"); }
}
class Child extends Parent {
    static void greet() { System.out.println("Child greet"); }
}
