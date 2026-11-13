package ib.java.avance.records;

import java.time.LocalDate;

public class BookDemo {
    static void main() {
        Book book1= new Book("Guerre et Paix","Leon Tolstoi", LocalDate.now().minusYears(100));
        Book book2= new Book("Guerre et Paix","Leon Tolstoi", LocalDate.now().minusYears(100));
        Book book3= new Book("Programmation Java avancee","J.MOLIERE",LocalDate.of(2022,06,1));

        System.out.println("Book1 equals Book2 = "+ book1.equals(book2));
        System.out.println("Book1 == Book2 = "+ (book1==book2));
    }
}
