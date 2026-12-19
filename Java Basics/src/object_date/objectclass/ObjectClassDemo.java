package object_date.objectclass;


import java.util.Objects;

class Person{
    private String name;
    private int age;

    //By Default, it returns package.className-hashcode
    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    public void setName(String name){
        this.name = name;
    }

    public void setAge(int age){
        this.age = age;
    }

    @Override
    public boolean equals(Object o) {
         if(this == o)
             return true;

         if(o == null || getClass() != o.getClass())
             return false;
         Person person = (Person) o;
         return age == person.age && Objects.equals(name, person.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name,age);
    }
}
public class ObjectClassDemo {
    static void main(String[] args) {
        Person person = new Person();
        person.setName("Devesh");
        person.setAge(24);

        Person person1 = new Person();
        person1.setName("Devesh");
        person1.setAge(24);

        person1 = person;

        System.out.println(person.toString());
        System.out.println(person.getClass()); // return the class that object belongs

        System.out.println(true);


    }
}
