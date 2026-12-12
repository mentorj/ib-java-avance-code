package ib.java.avance.fizzbuzz;

import io.vavr.API;

import java.util.function.Predicate;

import static io.vavr.API.*;


/**
 * classic FizzBuzz implementation with
 * VAVR pattern matching
 */
public class Fizzbuzz {
    Predicate<Integer> dividableBy5 = integer -> integer % 5 == 0;
    Predicate<Integer> dividableBy3 = integer -> integer % 3 == 0;

    public String fizzbuzz(int value){

        return API.Match(value).of(
                Case($((Integer x) -> (x%3==0 && x%5==0)),"FizzBuzz"),
                Case($((Integer x) -> (x.intValue() %3 ==0)),"Fizz"),
                Case($((Integer x)-> (x%5==0)),"Buzz"),
                Case($(),""+value)
        );
    }
}
