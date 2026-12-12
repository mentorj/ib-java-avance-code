package ib.java.avance.sealed;

import java.util.Arrays;

public class ReflectionSealedClassDemo {
    static void main() {
        Class day = DayOfWeek.class;
        System.out.println("DayOfWeek est scellee ?="+ day.isSealed());
        System.out.println("Day of Week permets les classes suivantes:");
        Arrays.asList(day.getPermittedSubclasses()).stream().forEach(System.out::println);
    }
}
