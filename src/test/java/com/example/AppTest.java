package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @Test
    void greetAvecNom() {
        assertEquals("Bonjour, Jenkins !", App.greet("Jenkins"));
    }

    @Test
    void greetAvecNomVide() {
        assertEquals("Bonjour, inconnu !", App.greet(""));
    }

    @Test
    void addDeuxNombres() {
        assertEquals(5, App.add(2, 3));
    }
}