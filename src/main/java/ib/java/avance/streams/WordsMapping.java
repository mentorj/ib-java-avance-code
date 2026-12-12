package ib.java.avance.streams;

import java.util.List;
import java.util.stream.Collectors;

public class WordsMapping {
    static void main() {
        String[] words = {"toto","tutu","tata","Albert","Alice","Sophie"};
        List<String> wordsList = List.of(words);
        // sequence typique filtrage/mapping/ etape terminale
        List<String> mappedList =wordsList.stream()
                .filter(word -> word.length()>4)
                .map(word -> word.toUpperCase())
                .collect(Collectors.toList());
        // 1 seule etape terminale
        // usage d'1 methode reference
        mappedList.stream().forEach(System.out::println);
    }
}
