package Methods;

import java.util.*;

public class Test {
    public static void main(String[] args){
        // String s =greet();
        // System.out.println(s);

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of a :");
        int A= sc.nextInt();
        System.out.print("Enter the value of b :");
        int B = sc.nextInt();
        Test t = new Test();

        t.swap(A,B);

    }

    // static String greet(){
    //     String greeting = "Hello World";
    //     return greeting;

    // }
   void swap(int num1,int num2){
        int temp = num1;
        num1 = num2;
        num2 = temp;
        System.out.println("A value is :" +num1 + " ,B value is :" +num2);
    }
}
