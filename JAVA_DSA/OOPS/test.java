package OOPS;
import java.util.*;

public class test {
    public static void main(String[] args) {
        // Student s1 = new Student(13,"Kushwaha",90.5f);

        // Student s2 = new Student(s1);
        // System.out.println(s2.rollno);

        // Student s3 = new Student();
        // System.out.println(s3.rollno);
        // System.out.println(s3.name);
        // System.out.println(s3.marks);

        // Student one  = new Student();
        // Student two = one;
        //                     // one and two are reference variable which are pointing to the same
        //                     //  object in the heap memory
        // one.name = " kunal ";
        // System.out.println(two.name);
        final A s = new A("kunal");
        s.name = "Other name";
        System.out.println(s.name);
        // A = new Student("Other Studet");


    }
}
class Student {
        int rollno;
        String name;
        float marks;

        Student() {
            // this.rollno = 12;
            // this.name = "Kunal";
            // this.marks = 84.5f;
            this(23,"Kushwaha",90.5f); // Student()
        }

        // Student(Student s) {
        //     this.rollno = s.rollno;
        // }

        Student(int rollno, String name, float marks) {
            this.rollno = rollno; //23
            this.name = name; //Kushwaha
            this.marks = marks;
        } 


        
}

class A {
    String name;

    A (String name) {
        this.name = name;
    }
}