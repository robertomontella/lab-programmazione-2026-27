package negozio;

public class Libro extends Articolo{
    private double prezzoCopertina;
    private int scontoPercentuale;

    public Libro(String codice, String descrizione, double prezzoCopertina, int scontoPercentuale){
        super(codice, descrizione);
        this.prezzoCopertina = prezzoCopertina;
        this.scontoPercentuale = scontoPercentuale;
    }

    public Libro(String codice, String descrizione, double prezzoCopertina){
        super(codice, descrizione);
        this.prezzoCopertina = prezzoCopertina;
    }

    @Override
    public double prezzoNetto() {
        return prezzoCopertina * (1 - scontoPercentuale / 100.0);
    }
}
