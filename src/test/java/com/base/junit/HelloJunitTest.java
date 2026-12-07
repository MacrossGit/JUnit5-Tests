package com.base.junit;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class HelloJunitTest {
    @Test()
    public void twoPlusTwoEqualsFour() {
        // arrage
        int a = 2;
        int b = 2;

        // act
        int result = a + b;

        // assert
        Assertions.assertEquals(4, result, "Ожидалось 4, получили 4");
    }

    @Test
    public void test1() {
        String str = "Какая-то строка";
        String substr = "Apple";
        boolean result = str.contains(substr);

        Assertions.assertFalse(result);
    }

    @Test()
    @DisplayName("Примеры тестов с аннотациями")
    public void test2() {
        Assertions.assertEquals(2, 2);
    }
}
