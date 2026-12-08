package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int liczbaOczek;
        System.out.println("Podaj liczbę oczek: ");
        liczbaOczek = scanner.nextInt();

        Kosc kosc1 = new Kosc(liczbaOczek);
        System.out.println("Liczba instancji klasy Kosc: "+Kosc.liczbaInstacji);
        System.out.println("Liczba oczek wyrzuconych: "+kosc1.liczbaOczek+" ("+kosc1.zwrocWartoscOczkaTekstem()+")");
        System.out.println("Nazwa pliku graficznego: "+kosc1.nazwyPlikow[kosc1.IdPlikuGraficznego]);

        Kosc kosc2 = new Kosc();
        System.out.println("Liczba instancji klasy Kosc: "+Kosc.liczbaInstacji);
        System.out.println("Liczba oczek wyrzuconych: "+kosc2.liczbaOczek+" ("+kosc2.zwrocWartoscOczkaTekstem()+")");
        System.out.println("Nazwa pliku graficznego: "+kosc2.nazwyPlikow[kosc2.IdPlikuGraficznego]);

    }
}