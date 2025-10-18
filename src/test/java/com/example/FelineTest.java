package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

@ExtendWith(MockitoExtension.class)
class FelineTest {
    @InjectMocks
    Feline feline;

    @Test
    void eatMeat() throws Exception {
        List<String> actual = feline.eatMeat();
        Assertions.assertEquals(List.of("Животные", "Птицы", "Рыба"), actual);
    }

    @Test
    void getFamily() {
        String actual = feline.getFamily();
        Assertions.assertEquals("Кошачьи", actual);
    }

    @Test
    void getKittens() {
        int actual = feline.getKittens();
        Assertions.assertEquals(1, actual);
    }

    @ParameterizedTest
    @ValueSource(ints = { 1, 2, 3 })
    void testGetKittens(int count) {
        int actual = feline.getKittens(count);
        Assertions.assertEquals(count, actual);
    }
}