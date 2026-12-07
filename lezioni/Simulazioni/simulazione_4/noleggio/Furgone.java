package noleggio;

public class Furgone extends Veicolo{
    private double[] pedaggi;

    public Furgone(Targa targa, String marca, double tariffaGiornaliera, double[] pedaggi){
        super(targa, marca, tariffaGiornaliera);
        this.pedaggi = pedaggi.clone();
    }
    public int numeroPedaggi(){
        return pedaggi.length;
    }

    public double somma(double[] pedaggi){
        double somma = 0;
        for (double d : pedaggi) {
            somma += d;
        }
        return somma;
    }

    @Override
    public double calcolaCosto(int giorni) {
        return getTariffaGiornaliera() * giorni + somma(pedaggi);
    }
}
