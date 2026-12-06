import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {

    /*
        ************************************************
        nazwa: rzucKoscmi
        opis: Losuje wyniki rzutu określoną liczbą kostek sześciennych (liczby całkowite z przedziału od 1 do 6) i zapisuje je do kolekcji.
        parametry: liczbaKostek - liczba całkowita określająca, iloma kostkami należy rzucić
        zwracany typ i opis: ArrayList<Integer> - lista zawierająca wylosowane liczby oczek na poszczególnych kostkach
        autor: <numer zdającego>
        ************************************************
        */
    public static ArrayList<Integer> rzucKoscmi(int liczbaKostek) {
        Random random = new Random();
        ArrayList<Integer> kosci = new ArrayList<>();

        for (int i = 0; i < liczbaKostek; i++) {
            int wylosowanaLiczba = random.nextInt(6) + 1;
            kosci.add(wylosowanaLiczba);
        }

        return kosci;
    }

    public static int policzPunkty(ArrayList<Integer> kosci) {
        ArrayList<Integer> liczbaWystapien = new ArrayList<>(List.of(0, 0, 0, 0, 0, 0, 0));

        for (int i = 0; i < kosci.size(); i++) {
            int oczka = kosci.get(i);
            liczbaWystapien.set(oczka, liczbaWystapien.get(oczka) + 1);
        }

        int punkty = 0;
        for (int i = 1; i < liczbaWystapien.size(); i++) {
            if (liczbaWystapien.get(i) > 1) {
                punkty += i * liczbaWystapien.get(i);
            }
        }

        return punkty;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int liczbaKostek = 0;
        String decyzja = "t";

        while (liczbaKostek < 3 || liczbaKostek > 10) {
            System.out.println("Ile kostek chcesz rzucić? (3-10)");
            liczbaKostek = scanner.nextInt();
        }

        while (decyzja.equals("t")) {
            ArrayList<Integer> kosci = rzucKoscmi(liczbaKostek);

            for (int i = 0; i < kosci.size(); i++) {
                System.out.println("Kostka " + (i + 1) + ": " + kosci.get(i));
            }

            int punkty = policzPunkty(kosci);
            System.out.println("Liczba uzyskanych punktów: " + punkty);

            System.out.println("Jeszcze raz? (t/n)");
            decyzja = scanner.next();
        }

        scanner.close();
    }
}