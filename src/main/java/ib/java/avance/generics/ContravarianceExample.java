package ib.java.avance.generics;

import java.util.ArrayList;
import java.util.List;

public class ContravarianceExample {
    static void main() {
        List<? super Number> numbers= new ArrayList<>();
        numbers.add(1);
        numbers.add(1L);
        numbers.add(1d);
        numbers.stream().forEach(System.out::println);
    }
}
