package noleggio;

public class Auto extends Veicolo{
    private int posti;

    public Auto(Targa targa, String marca, double tariffaGiornaliera, int posti){
        super(targa, marca, tariffaGiornaliera);
        this.posti = posti;
    }

    public int getPosti() {
        return posti;
    }

    @Override
    public double calcolaCosto(int giorni) {
        return getTariffaGiornaliera() * giorni;
    }
}
