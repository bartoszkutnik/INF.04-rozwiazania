public class Main {
    public static void main(String[] args) {
        Tablica tablica = new Tablica(21);
        tablica.wyswietlElementyTablicy();

        int indeksSzukania = tablica.znajdzIndeksSzukanejLiczby(5);
        if (indeksSzukania != -1) {
            System.out.println("Liczba 5 została znaleziona pod indeksem " + indeksSzukania);
        }

        int ileNieparzystych = tablica.wyswietlNieparzyste();
        System.out.println("Razem nieparzystych: " + ileNieparzystych);

        double srednia = tablica.sredniaWszystkichElementow();
        System.out.println("Średnia wszystkich elementów: " + srednia);
    }
}