package ib.java.avance.fizzbuzz;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.*;

public class FizzBuzzTest {

    @Test
    void whenCallingFizzBuzzGiven15ThenReceiveFizzBuzz() {
        Fizzbuzz fizzbuzz = new Fizzbuzz();
        assertThat(fizzbuzz.fizzbuzz(15)).isEqualTo("FizzBuzz");
    }

    @Test
    void whenCallingFizzBuzzGiven2ThenReceive2() {
        Fizzbuzz fizzbuzz = new Fizzbuzz();
        assertThat(fizzbuzz.fizzbuzz(2)).isEqualTo("2");
    }

    @ParameterizedTest
    @ValueSource(ints = {2, 4, 8,16})
    void whenCallingFizzBuzzWithSomeEvenValuesThenReceiveValue(int value) {
        Fizzbuzz fizzbuzz=new Fizzbuzz();
        assertThat(fizzbuzz.fizzbuzz(value)).isEqualTo(""+value);

    }


    private static Stream<Arguments> inputsAndResults() {
        return Stream.of(
                Arguments.of(1, "1"),
                Arguments.of(2, "2"),
                Arguments.of(4, "4"),
                Arguments.of(15, "FizzBuzz"),
                Arguments.of(30, "FizzBuzz"),
                Arguments.of(33, "Fizz"),
                Arguments.of(45, "FizzBuzz")
        );
    }
    @ParameterizedTest
    @MethodSource("inputsAndResults")
    void callingFizzBuzzWithInputsSpecifyingOutputs(int input,String expected){
        Fizzbuzz fizzbuzz=new Fizzbuzz();
        assertThat(fizzbuzz.fizzbuzz(input)).isEqualTo(expected);
    }
}
