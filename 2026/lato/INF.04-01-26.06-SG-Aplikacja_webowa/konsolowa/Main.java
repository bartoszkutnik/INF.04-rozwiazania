import java.util.Random;

public class Main {
    private static final Random random = new Random();
    public static void main(String[] args) {
        System.out.println("Wygenerowane hasła: ");
        for (int i = 0; i < 5; i++) {
            System.out.println(wygenerujHaslo());
        }

    }
    public static String wygenerujHaslo(){
        StringBuilder wygenerowaneHaslo = new StringBuilder();


        String maleLitery = "abcdefghijklmnopqrstuvwxyz";
        String duzeLitery = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String znakiDiaktryczne = "ąęłńóśżźĄĘŁŃÓŚŻŹ";
        String liczby = "0123456789";
        String znakiSpecjalne = "!@#$%^&*()_+";

        dodajLosoweZnaki(wygenerowaneHaslo, maleLitery, 3);
        dodajLosoweZnaki(wygenerowaneHaslo, duzeLitery, 3);
        dodajLosoweZnaki(wygenerowaneHaslo, znakiDiaktryczne, 2);
        dodajLosoweZnaki(wygenerowaneHaslo, liczby, 2);
        dodajLosoweZnaki(wygenerowaneHaslo, znakiSpecjalne, 2);

        return wygenerowaneHaslo.toString();
    }
    /******************************************
     nazwa metody:          dodajLosoweZnaki
     opis metody:           wstawia określoną liczbę losowych znaków z podanego zbioru w losowe miejsca obiektu StringBuilder
     parametry:             cel - obiekt StringBuilder, do którego wstawiane są znaki
                            zbiorZnakow - łańcuch znaków, z którego losowane są znaki
                            ilosc - liczba losowych znaków do wstawienia
     zwracany typ i opis:   brak
     autor:                 Bartosz Kutnik
     *******************************************/
    public static void dodajLosoweZnaki(StringBuilder cel, String zbiorZnakow, int ilosc){
        for (int i = 0; i < ilosc; i++) {
            char znak = zbiorZnakow.charAt(random.nextInt(zbiorZnakow.length()));
            int pozycja = random.nextInt(cel.length()+1);
            cel.insert(pozycja, znak);
        }
    }
}