package com.base.junit;

import org.junit.jupiter.api.*;

@DisplayName("Примеры тестов с аннотацией")
public class DisplayNameAndTagsTests {

    @Test
    @Tag("smoke")
    @DisplayName("Проверка соответствия")
    public void test1() {
        Assertions.assertEquals(3, 3, "Значения равны!");
    }

    @Test
    @Tag("regress")
    @DisplayName("Долгая проверка")
    public void test2() {
        Assertions.assertFalse(false, "Значения НЕ равны!");
    }

    @Test
    @Disabled("Временно отключен")
    public void test3() {
        //pass
    }

    @Test
    @Tag("smoke")
    @DisplayName("Четвертый тест")
    public void test4() {
        Assertions.assertEquals(3, 3, "Значения равны!");
    }
}
