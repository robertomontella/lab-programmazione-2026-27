package negozio;

public class Abbonamento extends Articolo{
    private double quotaMensile;
    private int mesi;

    public Abbonamento(String codice, String descrizione, double quotaMensile, int mesi){
        super(codice, descrizione);
        this.quotaMensile = quotaMensile;
        this.mesi = mesi;
    }

    @Override
    public double prezzoNetto() {
        if(mesi >= 12){
            return quotaMensile * mesi * 0.90;
        } else {
            return quotaMensile * mesi;
        }
    }

    @Override
    public double prezzoScontato(int percentuale) {
        int applicabile = Math.min(percentuale, 20);
        return prezzoIvato() * (1 - applicabile / 100.0);
    }

}
