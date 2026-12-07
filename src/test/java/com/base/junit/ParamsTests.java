package com.base.junit;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

public class ParamsTests {
    
    @ParameterizedTest(name = "Статус заказа: {0}")
    @ValueSource(strings = {"Sex", "Drugs", "Rock-n-Roll"})
    public void sucsessStatus(String status) {
        System.out.println("status = " + status);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, -2, 3, -4 ,5})
    public void test1(int number) {
        Assertions.assertTrue(number > 0, "Значение %d меньше нуля".formatted(number));
    }

    @ParameterizedTest(name = "{0} + {1} = {2}")
    @CsvSource({
            "2, 3, 5",
            "9, 4, 13",
            "0, -3, -3",
            "9, 8, 11"
    })
    public void sumTest(int a, int b, int result) {
        Assertions.assertEquals(a + b, result, "Выражениe не верно!");
    }
}
