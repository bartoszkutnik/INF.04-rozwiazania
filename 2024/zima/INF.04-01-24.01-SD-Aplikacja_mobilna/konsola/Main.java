import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String tekst;
        System.out.println("Podaj tekst do przetestowania metod: ");
        tekst = scanner.nextLine();
        scanner.close();

        System.out.println("Liczba samogłosek: "+TekstNarzedzia.zliczSamogloski(tekst));
        System.out.println("Tekst po usunięciu duplikatów: "+TekstNarzedzia.usunPowtorzenia(tekst));
    }
}