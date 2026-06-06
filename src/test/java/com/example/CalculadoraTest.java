package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraTest {

    Calculadora calc = new Calculadora();

    @Test
    void testSumar() {
        assertEquals(10, calc.sumar(5, 5));
    }

    @Test
    void testRestar() {
        assertEquals(5, calc.restar(10, 5));
    }

    @Test
    void testDividir() {
        assertEquals(5, calc.dividir(10, 2));
    }

    @Test
    void testDivisionPorCero() {
        assertThrows(
                IllegalArgumentException.class,
                () -> calc.dividir(10, 0)
        );
    }
}