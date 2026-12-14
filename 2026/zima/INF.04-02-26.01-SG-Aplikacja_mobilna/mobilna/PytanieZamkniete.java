package com.example.mobilna;

public class PytanieZamkniete extends Pytanie{
    public String odpowiedzA;
    public String odpowiedzB;
    public String odpowiedzC;
    private char poprawnaOdpowiedz;

    public PytanieZamkniete(String trescPytania, int plikZdjeciowyPytania, String odpowiedzA, String odpowiedzB, String odpowiedzC, char poprawnaOdpowiedz) {
        super(trescPytania, plikZdjeciowyPytania);
        this.odpowiedzA = odpowiedzA;
        this.odpowiedzB = odpowiedzB;
        this.odpowiedzC = odpowiedzC;
        this.poprawnaOdpowiedz = poprawnaOdpowiedz;
    }

    @Override
    public boolean sprawdzOdpowiedz(char odpowiedz) {
        if(odpowiedz == this.poprawnaOdpowiedz){
            this.czyOdpowiedzPoprawna = true;
            return true;
        }else{
            this.czyOdpowiedzPoprawna = false;
            return false;
        }
    }
}
