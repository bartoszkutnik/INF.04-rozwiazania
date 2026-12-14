import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        Pytanie pytanie = new Pytanie();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj treść pytania: ");
        String trescPytania = scanner.nextLine();

        System.out.print("Podaj nazwę pliku graficznego: ");
        String nazwaPlikuPytania = scanner.nextLine();

        System.out.print("Podaj odpowiedź A: ");
        String odpowiedzA = scanner.nextLine();

        System.out.print("Podaj odpowiedź B: ");
        String odpowiedzB = scanner.nextLine();

        System.out.print("Podaj odpowiedź C: ");
        String odpowiedzC = scanner.nextLine();

        System.out.print("Podaj poprawną odpowiedź (A/B/C): ");
        char poprawnaOdpowiedz = scanner.nextLine().charAt(0);
        PytanieZamkniete pytanieZamkniete = new PytanieZamkniete(trescPytania, nazwaPlikuPytania, odpowiedzA, odpowiedzB, odpowiedzC, poprawnaOdpowiedz);

        System.out.print("Twoja odpowiedź (A/B/C): ");
        char odpowiedzNaPytanie = scanner.nextLine().charAt(0);

        if(pytanieZamkniete.sprawdzOdpowiedz(odpowiedzNaPytanie)){
            System.out.println("Odpowiedz prawidlowa");
        }else{
            System.out.println("Odpowiedz nieprawidlowa");
        }
    }
}