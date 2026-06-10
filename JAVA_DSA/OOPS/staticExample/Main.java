package OOPS.staticExample;

public class Main {
    public static void main(String[] args) {
        Human h1 = new Human("avinash",20,false);

        System.out.println(Human.population);
        Human h2 = new Human("Karthik",22,true);
        // System.out.println(h1.name);
        // System.out.println(h1.age);
        // System.out.println(h1.married);
       
        System.out.println(Human.population);
    }
}
