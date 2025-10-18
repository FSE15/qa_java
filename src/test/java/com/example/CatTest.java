package com.example;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

@ExtendWith(MockitoExtension.class)
public class CatTest {

    @Spy
    Feline predator;

    @Test
    void getSoundTest() {
        Cat cat = new Cat(predator);
        String actual = cat.getSound();
        Assertions.assertEquals("Мяу", actual);
    }

    @Test
    void getFoodTest() throws Exception {
        Cat cat = new Cat(predator);
        List<String> actual = cat.getFood();
        Assertions.assertEquals(List.of("Животные", "Птицы", "Рыба"), actual);
    }
}
