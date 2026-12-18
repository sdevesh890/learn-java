package oop.abstraction;


interface ChatAgent{
    void sayHello();
}
public interface InterfaceDemo extends ChatAgent {
    static int agentId = 123;
    final  int limit = 1024;
    int size = 122; //implicitly static and final by default
    void agentWork();

    // JAVA - 8 added static/private methods with bodies to interface
    private void agentSize(){
        System.out.println("I am working...");
    }

    static void agentSize2(){
        System.out.println("I am working...");
    }

    default void agentVersion(){
        System.out.println("chatAgent Astra 2");
    }
}
