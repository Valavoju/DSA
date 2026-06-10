package OOPS.PackA;

import static OOPS.PackB.Message.message;// if we waant to call the method directly in the impoert stmt we have to use static keyword if it is only static method .

// import OOPS.PackB.Message;  //we can also import the class without static key word and then use the class to call the method of other package .

public class Greetings {
    public static void main(String[] args) {
        System.out.println("Hello World");
        message();
        // Message.message() we can call using the class name only if we didnt use the static keyword in the import statment ;

    }
    
}
