package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KoscTest {

    @Test
    void wyrzuconaWartoscJestWZakresieOdJedenDoSzesc() {
        Kosc kosc = new Kosc();
        for (int i = 0; i < 100; i++) {
            kosc.rzutKoscia();
            assertTrue(kosc.liczbaOczek >= 1 && kosc.liczbaOczek <= 6);
        }
    }
    @Test
    void wartoscNaKosciPozostajeBezZmianJezeliKoscNieJestDostepna(){
        Kosc kosc = new Kosc(3);
        kosc.zablokujKosc();

        for (int i = 0; i < 20; i++) {
            kosc.rzutKoscia();
            assertEquals(3, kosc.liczbaOczek);
        }
    }
}