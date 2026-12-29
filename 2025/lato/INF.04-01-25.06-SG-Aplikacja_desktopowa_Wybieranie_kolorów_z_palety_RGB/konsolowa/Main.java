import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ile wygenerować losowań?");
        int liczbaZestawow = scanner.nextInt();

        ArrayList<Set<Integer>> zestawyLiczb = wypelnijKolekcje(liczbaZestawow);
        wyswietlLosowania(zestawyLiczb);
        int[] wystapieniaLiczb = zliczWystapienia(zestawyLiczb);
        wypiszWystapienia(wystapieniaLiczb);

        scanner.close();
    }

    public static ArrayList<Set<Integer>> wypelnijKolekcje(int liczbaZestawow) {
        ArrayList<Set<Integer>> zestawyLiczb = new ArrayList<>();
        Random random = new Random();

        for (int i = 0; i < liczbaZestawow; i++) {
            Set<Integer> zestaw = new HashSet<>();
            while (zestaw.size() != 6) {
                zestaw.add(random.nextInt(49) + 1);
            }
            zestawyLiczb.add(zestaw);
        }

        return zestawyLiczb;
    }

    public static void wyswietlLosowania(ArrayList<Set<Integer>> zestawyLiczb) {
        for (int i = 0; i < zestawyLiczb.size(); i++) {
            System.out.print("Losowanie " + (i + 1) + ": ");
            for (int liczba : zestawyLiczb.get(i)) {
                System.out.print(liczba + " ");
            }
            System.out.println();
        }
    }

    public static int[] zliczWystapienia(ArrayList<Set<Integer>> zestawyLiczb) {
        int[] wystapieniaLiczb = new int[50];
        for (Set<Integer> zestaw : zestawyLiczb) {
            for (int liczba : zestaw) {
                wystapieniaLiczb[liczba]++;
            }
        }
        return wystapieniaLiczb;
    }

//    *******************************************************************
//    nazwa funkcji: wypiszWystapienia
//    opis funkcji: funkcja wypisuje liczbe wystapien liczb od 1 do 49
//    parametry: int[] wystapieniaLiczb - parametr przetrzymuje tablice wystapienLiczb
//    zwracany typ i opis: brak
//    autor: Bartosz Kutnik
//    *******************************************************************
    public static void wypiszWystapienia(int[] wystapieniaLiczb) {
        for (int i = 1; i <= 49; i++) {
            System.out.println("Wystąpienia liczby " + i + ": " + wystapieniaLiczb[i]);
        }
    }
}
