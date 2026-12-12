package ib.java.avance.var;

public class DemoInference {
    static void main() {
        // no inference here
        String myString = "toto";
        // compiler inferes the correct type
        var myOther = "tata";
        System.out.println("myOther type is = "+ myOther.getClass().getName());
    }
}
