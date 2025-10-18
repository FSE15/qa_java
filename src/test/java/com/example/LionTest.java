package com.example;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

@ExtendWith(MockitoExtension.class)
public class LionTest {
    @Spy
    Feline predator;

    @ParameterizedTest
    @ValueSource(strings = {"Самец", "Самка", "Другое"})
    void constructorTest(String sex) {
        if ("Другое".equals(sex)) {
            Assertions.assertThrows(Exception.class, () -> new Lion(sex, predator));
        } else {
            Assertions.assertDoesNotThrow(() -> new Lion(sex, predator));
        }
    }

    @Test
    void getKittensTest() throws Exception {
        Lion lion = new Lion("Самец", predator);
        int actual = lion.getKittens();
        Assertions.assertEquals(1, actual);
    }

    @ParameterizedTest
    @ValueSource(strings = {"Самец", "Самка"})
    void doesHaveMane(String sex) throws Exception {
        Lion lion = new Lion(sex, predator);
        boolean actual = lion.doesHaveMane();
        Assertions.assertEquals("Самец".equals(sex), actual);
    }

    @Test
    void getFood() throws Exception {
        Lion lion = new Lion("Самец", predator);
        List<String> actual = lion.getFood();
        Assertions.assertEquals(List.of("Животные", "Птицы", "Рыба"), actual);
    }
}
