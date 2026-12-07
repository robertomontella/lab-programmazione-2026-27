package clinica;

public class Esame extends Prestazione{
    private String  tipo;
    private double[] costiSingoli;

    public Esame(String codice, Orario orario, String tipo, double[] costiSingoli){
        super(codice, orario);
        this.costiSingoli = costiSingoli.clone();
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public int numeroVoci(){
        return costiSingoli.length;
    }


    public double somma(double[] costiSingoli){
        double tot=0;
        for (double d : costiSingoli) {
            tot += d;
        }
        return tot;
    }

    @Override
    public double costoFinale() {
        return somma(costiSingoli);
    }

    @Override
    public String descrizione() {
        return getCodice() + " - Esame " + tipo + " (" + numeroVoci() + " voci) alle " + getOrario(); 
    }
}
