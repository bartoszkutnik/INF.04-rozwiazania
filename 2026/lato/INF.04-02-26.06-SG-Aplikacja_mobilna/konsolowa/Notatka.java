import java.time.LocalDate;

public class Notatka {
    public String tytul;
    public String tresc;
    public boolean czyWazna;
    public LocalDate data;

    public Notatka(String tytul, String tresc, boolean czyWazna) {
        this.tytul = tytul;
        this.tresc = tresc;
        this.czyWazna = czyWazna;
        this.data = LocalDate.now();
    }

    public Notatka(String tytul) {
        this.tytul = tytul;
        this.tresc = "";
        this.czyWazna = false;
        this.data = LocalDate.now();
    }

//    nazwa: wypiszNotatke
//    opis: wypisuje informacje notatki (tytul, tresc, priorytet, date utworzenia)
//    parametry: brak
//    zwracany typ: brak
//    autor: Bartosz Kutnik
    public void wypiszNotatke() {
        System.out.println("_______________________");
        if (this.czyWazna) {
            System.out.println("Notatka WAŻNA! " + this.tytul);
        } else {
            System.out.println("Notatka " + this.tytul);
        }
        System.out.println(this.tresc);
        System.out.println(this.data);
        System.out.println("_______________________");
    }
}
