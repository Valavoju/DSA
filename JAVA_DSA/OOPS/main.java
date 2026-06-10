package OOPS;

// class College {
//     String branchname;
//     int rollno;
// }

class Chaishop {
    String name;
    int cupssold;
    int pricepercup = 10;

    public Chaishop(String n , int csold , int ppc) {
        this.name = n;
        this.cupssold = csold;
        this.pricepercup = ppc;
    }
    public void AnnaChai(int mem) {
        cupssold = cupssold + mem;
    }

    public void Revenue() {
        System.out.println("Revenue : " + (cupssold * pricepercup));
    }

    public void display() {
        System.out.println("Name : " + this.name);
        System.out.println("Cups Sold : " + this.cupssold);
        System.out.println("Price per cup : " + this.pricepercup);
        Revenue();

    }
}

public class main {
    // public static void main(String[] args) {
    //     // College c1 = new College();
    //     // c1.branchname = "CSE";
    //     // c1.rollno = 58;

    //     // System.out.println(c1.branchname);
    //     // System.out.println(c1.rollno);
    //     int a = 10;

    //     // Branch 1
    //     Chaishop cs1 = new Chaishop("Adda" , 5); // new keyword  is used to create an object of a class 
    //     // cs1.name = "Bahubali Chai";
    //     // cs1.cupssold = 100;



    //     cs1.display();
    //     // System.out.println("Name : " + cs1.name);
    //     // System.out.println("Cups Sold : " + cs1.cupssold);

    //     // Branch 2
    //     // Chaishop cs2 = new Chaishop();
    //     // cs2.name = "Chai Point";
    //     // cs2.cupssold = 150;
    //     // System.out.println("Name : " + cs2.name);
    //     // System.out.println("Cups Sold :" + cs2.cupssold);


    // }


    public static void main(String[] args) {

        Chaishop branch1 = new Chaishop("Bahubali Chai", 0, 10);
        branch1.AnnaChai(10);
        branch1.display();
        // System.out.println("Name : " + branch1.name);
        // System.out.println("Cups Sold : " + branch1.cupssold);


        // Chaishop branch2 = new Chaishop("Pokiri Chai", 150, 10);
        // branch2.display();

        


    }
}
