public abstract class Pytanie {
    protected String trescPytania;
    protected String nazwaPlikuPytania;
    protected boolean czyOdpowiedzPoprawna;

    public Pytanie(String trescPytania, String nazwaPlikuPytania) {
        this.trescPytania = trescPytania;
        this.nazwaPlikuPytania = nazwaPlikuPytania;
        this.czyOdpowiedzPoprawna = false;
    }
    public abstract boolean sprawdzOdpowiedz(char odpowiedz);
}
