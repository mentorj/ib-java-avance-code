package ib.java.avance.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupingCollections {
    private static record Book(String title,int publishYear,String editor){}

    static void main() {
        Book b1 = new Book("Martine a la plage",1978,"Dupuis");
        Book b2 = new Book("Martine au  ski",1979,"Dupuis");
        Book b3 = new Book("Martine joue au tennis",1977,"Dupuis");
        Book b4 = new Book("Dev Java professionnel",2022,"Eyrolles");
        List<Book> bookList = new ArrayList<>();
        bookList.add(b1);
        bookList.add(b2);
        bookList.add(b3);
        bookList.add(b4);

        boolean allBefore2k = bookList.stream().allMatch(b->b.publishYear()<2000);
        boolean atLeastOneAfter2k = bookList.stream().anyMatch(b->b.publishYear()>2000);

        Map<Boolean,List<Book>> booksByYearPredicate = bookList.stream()
                .collect(Collectors.groupingBy(book -> book.publishYear()>2000));
        booksByYearPredicate.entrySet().stream().forEach(System.out::println);
    }
}
