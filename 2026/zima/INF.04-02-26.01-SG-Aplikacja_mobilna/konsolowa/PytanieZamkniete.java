public class PytanieZamkniete extends Pytanie{
    private String odpowiedzA;
    private String odpowiedzB;
    private String odpowiedzC;
    private char poprawnaOdpowiedz;

    public PytanieZamkniete(String trescPytania, String nazwaPlikuPytania, String odpowiedzA, String odpowiedzB, String odpowiedzC, char poprawnaOdpowiedz) {
        super(trescPytania, nazwaPlikuPytania);
        this.odpowiedzA = odpowiedzA;
        this.odpowiedzB = odpowiedzB;
        this.odpowiedzC = odpowiedzC;
        this.poprawnaOdpowiedz = poprawnaOdpowiedz;
    }

    @Override
    public boolean sprawdzOdpowiedz(char odpowiedz) {
        if(odpowiedz == this.poprawnaOdpowiedz){
            this.czyOdpowiedzPoprawna = true;
            return true;
        }else{
            this.czyOdpowiedzPoprawna = false;
            return false;
        }
    }
}
