public class Main {
    static int n = 100;

    public static void main(String[] args) {
        boolean[] tab = new boolean[n + 1];

        wypelnij(tab);
        sito(tab);
        wypiszLiczbyPierwsze(tab);
    }

    /**************************************************
     nazwa funkcji: wypelnij
     parametry wejściowe: boolean[] tab - tablica
     logiczna, która zostanie wypełniona
     wartościami true
     wartość zwracana: brak
     informacje: Funkcja wypełnia tablicę
     wartościami true od indeksu 2 do końca tablicy.
     autor: 0000000000
     **************************************************/
    public static void wypelnij(boolean[] tab) {
        for (int i = 2; i < tab.length; i++) {
            tab[i] = true;
        }
    }

    public static void sito(boolean[] tab) {
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (tab[i]) {
                for (int j = 2 * i; j <= n; j += i) {
                    tab[j] = false;
                }
            }
        }
    }


    public static void wypiszLiczbyPierwsze(boolean[] tab) {
        System.out.print("Liczby pierwsze w przedziale 2.." + n + " to: ");

        for (int i = 2; i <= n; i++) {
            if (tab[i]) {
                System.out.print(i + ", ");
            }
        }
        System.out.println();
    }
}