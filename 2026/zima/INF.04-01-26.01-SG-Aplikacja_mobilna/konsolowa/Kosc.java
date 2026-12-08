package org.example;

import java.util.Random;

public class Kosc {
    public static int liczbaInstacji;
    public String nazwyPlikow[] = {
            "kosc0.png",
            "kosc1.png",
            "kosc2.png",
            "kosc3.png",
            "kosc4.png",
            "kosc5.png",
            "kosc6.png",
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

    public String zwrocWartoscOczkaTekstem() {
        switch (this.liczbaOczek) {
            case 0:
                return "zero";
            case 1:
                return "jeden";
            case 2:
                return "dwa";
            case 3:
                return "trzy";
            case 4:
                return "cztery";
            case 5:
                return "pięć";
            case 6:
                return "sześć";
            default:
                return "zero";
        }
    }
}
