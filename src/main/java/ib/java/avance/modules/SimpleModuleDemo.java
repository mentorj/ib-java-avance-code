package ib.java.avance.modules;

public class SimpleModuleDemo {
    static void main() {
        Module module = SimpleModuleDemo.class.getModule();
        System.out.println("Name for the module containing this class = "+module.getName());
        System.out.println("Is the module named?"+ module.isNamed());
    }
}
