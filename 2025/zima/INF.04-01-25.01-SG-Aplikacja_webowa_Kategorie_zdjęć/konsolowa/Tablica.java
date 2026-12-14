import java.util.Random;

public class Tablica {
    private int[] tablica;
    private int liczbaElementowTablicy;

    public Tablica(int liczbaElementowTablicy) {
        this.liczbaElementowTablicy = liczbaElementowTablicy;
        Random random = new Random();
        this.tablica = new int[liczbaElementowTablicy];

        for (int i = 0; i < this.liczbaElementowTablicy; i++) {
            this.tablica[i] = random.nextInt(1000) + 1;
        }
    }

//**********************************************
//    nazwa metody: wyswietlElementyTablicy
//    opis metody: metoda wyswietla wszystkie elementy tablicy wraz z ich indeksem
//    parametry: brak
//    zwracany typ i opis: brak
//    autor: Bartosz Kutnik
//***********************************************
    public void wyswietlElementyTablicy() {
        for (int i = 0; i < this.liczbaElementowTablicy; i++) {
            System.out.println(i + ": " + this.tablica[i]);
        }
    }

    public int znajdzIndeksSzukanejLiczby(int szukanaLiczba) {
        for (int i = 0; i < this.liczbaElementowTablicy; i++) {
            if (this.tablica[i] == szukanaLiczba) {
                return i;
            }
        }
        return -1;
    }

    public int wyswietlNieparzyste() {
        int licznikNieparzystych = 0;
        System.out.println("Liczby nieparzyste:");
        for (int i = 0; i < this.liczbaElementowTablicy; i++) {
            if (this.tablica[i] % 2 != 0) {
                licznikNieparzystych++;
                System.out.println(this.tablica[i]);
            }
        }
        return licznikNieparzystych;
    }

    public int sredniaWszystkichElementow() {
        int sumaWszystkich = 0;
        for (int i = 0; i < this.liczbaElementowTablicy; i++) {
            sumaWszystkich += this.tablica[i];
        }
        return sumaWszystkich / this.liczbaElementowTablicy;
    }
}
