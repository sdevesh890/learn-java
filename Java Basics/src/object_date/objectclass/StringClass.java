package object_date.objectclass;

public class StringClass {


    static void main(String[] args) {
        String subject = "Java";
        String subject2 = "Java";
        String subject3 = new String("Java");

        System.out.println(subject == subject2);
        System.out.println(subject2 == subject3); // false because == operator check the reference not the content
        System.out.println(subject.equals(subject3));


        //contains
        System.out.println(subject.contains("ava"));

        //indexOf - return the index of the args else -1
        System.out.println(subject.indexOf("av"));


    }
}
