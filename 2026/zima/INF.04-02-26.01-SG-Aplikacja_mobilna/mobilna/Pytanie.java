package com.example.mobilna;

public abstract class Pytanie {
    protected String trescPytania;
    protected int plikZdjeciowyPytania;
    protected boolean czyOdpowiedzPoprawna;

    public Pytanie(String trescPytania, int plikZdjeciowyPytania) {
        this.trescPytania = trescPytania;
        this.plikZdjeciowyPytania = plikZdjeciowyPytania;
        this.czyOdpowiedzPoprawna = false;
    }
    public abstract boolean sprawdzOdpowiedz(char odpowiedz);
}

