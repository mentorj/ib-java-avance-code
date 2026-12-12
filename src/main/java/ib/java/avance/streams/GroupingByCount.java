package ib.java.avance.streams;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class GroupingByCount {
    public static void main(String[] args) {
        List<String> strings = new ArrayList<>();
        strings.add("Hello");
        strings.add("Ram");
        strings.add("Hello");
        strings.add("Sam");
        strings.add("Hello");
        strings.add("Yam");
        strings.add("Hello");
        strings.add("Raj");
        strings.add("Hello");
        strings.add("Raj");
        Map<String, Long> countMap = strings.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println("Count : "+countMap);
    }
}