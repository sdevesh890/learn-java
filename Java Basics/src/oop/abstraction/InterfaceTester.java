package oop.abstraction;

//Multiple - Inheritance.
public class InterfaceTester implements InterfaceDemo, ChatAgent {

    @Override
    public void agentWork() {
        System.out.println("I am working...");
    }

    static void main(String[] args) {
        InterfaceDemo tester = new InterfaceTester();
        ChatAgent tester2 = new InterfaceTester();
        tester2.sayHello();
        tester.agentWork();
    }

    @Override
    public void sayHello() {
        System.out.println("Hello World!");
    }
}
