import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String tytulNotatkiDrugiej;
        System.out.println("Podaj tytuł notatki: ");
        tytulNotatkiDrugiej = scanner.nextLine();
        Notatka notatka1 = new Notatka("tenis", "Gra z Ewą w poniedziałek", true);
        Notatka notatka2 = new Notatka(tytulNotatkiDrugiej);
        notatka1.wypiszNotatke();
        notatka2.wypiszNotatke();
    }
}