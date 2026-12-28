package generics;


//Without Generics
class Box{
    Object value;
    void setValue(Object value){
        this.value = value;
    }
    Object getValue(){
        return value;
    }
}

//With Generics
class Box1<T>{
    T value;
    void setValue(T value){
        this.value = value;
    }
    T getValue(){ return value; }
}

//Generic method
class Calculation{
    <T> void printData(T data)
    {
        System.out.println(data);
    }

    <T> void printArray(T[] data)
    {
        for(T t:data)
        {
            System.out.println(t);
        }
    }
}

public class GenericsClass {
    static void main(String[] args) {
//        Box box = new Box();
//        Box box1 = new Box();
//        box.setValue(1);
//        box.setValue("Hello");
//
//
//        Integer num = (Integer) box.getValue(); //we need typecasting when retrieving values.

        Box1<Integer> box2 = new Box1<>();
        box2.setValue(2);
        Integer value = box2.getValue(); //Don't need typecasting to retrieving the value.
        System.out.println(box2.getValue());

        //One class but can reuse for multiple data-type
//        Box1<String> box = new Box1<>();
//        box.setValue("hello");

        Integer[] arrInteger = { 10, 20, 30, 40, 50, 60 };
        Character[] arrChar = { 'I', 'N', 'F', 'O', 'S', 'Y', 'S' };
        Double[] arrDouble = { 100.1, 200.1, 300.1, 400.1, 500.1, 600.1 };

        Calculation calculation = new Calculation();
//        calculation.printData(101);
//        calculation.printData("Hello");

        calculation.printArray(arrInteger);
        calculation.printArray(arrChar);
        calculation.printArray(arrDouble);



    }
}
