import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String pesel = "55030101193";
        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj numer PESEL: ");
        pesel = scanner.nextLine();
        scanner.close();
        char plec = sprawdzPlec(pesel);
        if (plec == 'K') {
            System.out.println("Kobieta");
        } else {
            System.out.println("Mężczyzna");
        }
        if (sprawdzSumeKontrolna(pesel)) {
            System.out.println("Suma kontrolna jest zgodna. Pesel jest prawidłowy");
        } else {
            System.out.println("Suma kontrolna jest niezgodna. Pesel jest nieprawidłowy.");
        }

    }

//    ******************************************
//    nazwa funkcji: sprawdzPlec
//    opis funkcji: funkcja sprawdza plec w numerze PESEL
//    parametry: String pesel - zmienna tekstowa przechowująca numer PESEL
//    zwracany typ i opis: zwracany jest pojedynczy znak typu char. "K" jesli płeć to kobieta, "M" jeśli płeć to mężczyzna.
//    autor: Bartosz Kutnik
//    ******************************************
    public static char sprawdzPlec(String pesel) {
        int numerPlci = Character.getNumericValue(pesel.charAt(9));
        if (numerPlci % 2 == 0) {
            return 'K';
        } else {
            return 'M';
        }
    }

    public static boolean sprawdzSumeKontrolna(String pesel) {
        int[] wagi = {1, 3, 7, 9, 1, 3, 7, 9, 1, 3};
        int S = 0, M, R;
        for (int i = 0; i < 10; i++) {
            int cyfra = Character.getNumericValue(pesel.charAt(i));
            S += cyfra * wagi[i];
        }
        int cyfraKontrolna = Character.getNumericValue(pesel.charAt(10));
        M = S % 10;
        if (M == 0) R = 0;
        else R = 10 - M;
        return cyfraKontrolna == R;
    }
}