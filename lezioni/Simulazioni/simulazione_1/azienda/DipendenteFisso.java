package azienda;

public class DipendenteFisso extends Dipendente{

    private final double mensile;

    public DipendenteFisso(String nome, double mensile){
        super("fisso", nome);
        this.mensile = mensile;
    }

    @Override
    public double stipendioLordo() {
        return mensile;
    }

    @Override
    public double stipendioNetto() {
        return mensile*0.78;
    }

    @Override
    public DipendenteFisso clone() throws CloneNotSupportedException {
        return (DipendenteFisso) super.clone();
    }
}
