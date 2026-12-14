public class Pralka extends Urzadzenie{
    private int numerProgramu = 0;

    public int ustawNumerProgramu(int numerProgramu){
        if(numerProgramu >= 1 && numerProgramu <= 12){
            this.numerProgramu = numerProgramu;
        }else{
            this.numerProgramu = 0;
        }
        return this.numerProgramu;
    }
}
