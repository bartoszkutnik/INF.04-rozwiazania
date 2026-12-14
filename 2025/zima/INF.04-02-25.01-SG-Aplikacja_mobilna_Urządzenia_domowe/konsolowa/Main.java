import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Pralka pralka = new Pralka();
        Odkurzacz odkurzacz = new Odkurzacz();
        Scanner scanner = new Scanner(System.in);
        int numerPrania;
        System.out.println("Podaj numer prania 1..12");
        numerPrania = scanner.nextInt();
        int numerProgramu = pralka.ustawNumerProgramu(numerPrania);
        if(numerProgramu == 0){
            System.out.println("Podano niepoprawny numer programu");
        }else{
            System.out.println("Program został ustawiony");
        }
        odkurzacz.on();
        odkurzacz.on();
        odkurzacz.on();
        odkurzacz.wyswietlKomunikat("Odkurzacz wyładował się");
        odkurzacz.off();


    }
}