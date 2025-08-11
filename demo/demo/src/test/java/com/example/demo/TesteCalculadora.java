package com.example.demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TesteCalculadora {
    @Test
    public void testSomar() {
        Calculadora calc = new Calculadora();
        assertEquals(5,calc.somar(2,3));


    }
}
