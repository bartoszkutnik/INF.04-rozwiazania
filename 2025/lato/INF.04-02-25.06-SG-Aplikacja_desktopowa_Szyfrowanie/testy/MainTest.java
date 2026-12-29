package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void kluczDodatniWartoscMniejszaOdDlugosciAlfabetu() {
        assertEquals("def", Main.zaszyfrujCezarem("abc", 3));
    }

    @Test
    void literyWTekscieIKluczWychodzaPozaAlfabet() {
        assertEquals("abc", Main.zaszyfrujCezarem("xyz", 3));
    }

    @Test
    void kluczUjemnyOdszyfrowywanie(){
        assertEquals("abc", Main.zaszyfrujCezarem("def", -3));
    }

    @Test
    void kluczWiekszyNizDlguoscAlfabetu(){
        assertEquals("def", Main.zaszyfrujCezarem("abc", 29));
    }

    @Test
    void spacjaWTekscie(){
        assertEquals("cd ef", Main.zaszyfrujCezarem("ab cd", 2));
    }
}