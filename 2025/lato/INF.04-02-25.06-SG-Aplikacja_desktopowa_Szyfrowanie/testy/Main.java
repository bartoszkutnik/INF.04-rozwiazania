package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String tekstJawny;
        int klucz;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj tekst jawny: ");
        tekstJawny = scanner.nextLine();
        System.out.println("Podaj wartość klucza: ");
        klucz = scanner.nextInt();

        String zaszyfrowanyTekst = zaszyfrujCezarem(tekstJawny,klucz);

        System.out.println("Zaszyfrowany tekst: "+zaszyfrowanyTekst);
    }

    public static String zaszyfrujCezarem(String tekstJawny, int klucz) {
        StringBuilder zaszyfrowanyTekst = new StringBuilder();

        for (int i = 0; i < tekstJawny.length(); i++) {
            char znak = tekstJawny.charAt(i);

            if (znak >= 'a' && znak <= 'z') {
                int pozycja = znak - 'a';
                int nowaPozycja = (pozycja + klucz) % 26;
                if (nowaPozycja < 0) {
                    nowaPozycja += 26;
                }
                char zaszyfrowanyZnak = (char) (nowaPozycja + 'a');
                zaszyfrowanyTekst.append(zaszyfrowanyZnak);
            } else {
                zaszyfrowanyTekst.append(znak);
            }
        }


        return zaszyfrowanyTekst.toString();
    }
}