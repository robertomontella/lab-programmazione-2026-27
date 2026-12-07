package negozio;


public abstract class Articolo implements Prezzabile{
    public final static double IVA = 0.22;
    private final String codice;
    private final String descrizione;
    private static int contatore;

    public Articolo(String codice, String descrizione){
        this.codice = codice;
        this.descrizione = descrizione;
        contatore++;
    }
    
    public static int getContatore(){
        return contatore;
    }

    public String getCodice(){
        return codice;
    }

    public String getDescrizione(){
        return descrizione;
    }

    @Override
    public double prezzoIvato() {
        return prezzoNetto() * (1+IVA);
    }

    @Override
    public String toString() {
        return codice + " - " + descrizione;
    }
    
    public abstract double prezzoNetto();

}
