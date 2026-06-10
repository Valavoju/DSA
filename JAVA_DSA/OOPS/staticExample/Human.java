package OOPS.staticExample;

public class Human {
    String name;
    int age;
    boolean married;
    static long population;

    static void message() {
        System.out.println("Hello From Human class");
    }

    public Human(String name, int age, boolean married) {
        this.name = name;
        this.age = age;
        this.married = married;
        Human.population += 1;
        message();
  


    }
}
