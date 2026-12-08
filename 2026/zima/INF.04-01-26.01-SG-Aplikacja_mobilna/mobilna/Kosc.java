package com.example.mobilna;

import java.util.Random;

public class Kosc {
    public static int liczbaInstacji;
    int[] zdjeciaPliki = {
            R.drawable.kosc0,
            R.drawable.kosc1,
            R.drawable.kosc2,
            R.drawable.kosc3,
            R.drawable.kosc4,
            R.drawable.kosc5,
            R.drawable.kosc6,
    };
    public int liczbaOczek;
    public int IdPlikuGraficznego;
    public boolean czyKoscDostepna;

    public Kosc(int liczbaOczek) {
        if (liczbaOczek < 1 || liczbaOczek > 6) {
            this.liczbaOczek = 0;
            this.IdPlikuGraficznego = 0;
        } else {
            this.liczbaOczek = liczbaOczek;
            this.IdPlikuGraficznego = liczbaOczek;
        }
        this.czyKoscDostepna = true;
        liczbaInstacji++;
    }

    public Kosc() {
        Random random = new Random();
        int wylosowanaLiczba = random.nextInt(6) + 1;
        this.liczbaOczek = wylosowanaLiczba;
        this.IdPlikuGraficznego = wylosowanaLiczba;
        this.czyKoscDostepna = true;
        liczbaInstacji++;
    }

    public void rzutKoscia() {
        if (czyKoscDostepna) {
            Random random = new Random();
            int wylosowanaLiczba = random.nextInt(6) + 1;
            this.liczbaOczek = wylosowanaLiczba;
            this.IdPlikuGraficznego = wylosowanaLiczba;
        }
    }

    public void zablokujKosc() {
        this.czyKoscDostepna = false;
    }
    public void odblokujKosc(){
        this.czyKoscDostepna = true;
    }
}

