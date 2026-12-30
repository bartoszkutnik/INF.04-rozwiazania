package com.example.mobilna;

public class Notatka {
    public String tytul;
    public String tresc;
    public boolean czyWazna;

    public Notatka(String tytul, String tresc) {
        this.tytul = tytul;
        this.tresc = tresc;
        this.czyWazna = false;
    }

    @Override
    public String toString() {
        return tytul + "\n" + tresc;
    }
}
