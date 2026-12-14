public class Odkurzacz extends Urzadzenie{
    private boolean stanOdkurzacza = false;

    public void on(){
        if(!stanOdkurzacza){
            this.stanOdkurzacza = true;
            wyswietlKomunikat("Odkurzacz włączono");
        }
    }
    public void off(){
        if(stanOdkurzacza){
            this.stanOdkurzacza = false;
            wyswietlKomunikat("Odkurzacz wyłączono");
        }
    }
}
