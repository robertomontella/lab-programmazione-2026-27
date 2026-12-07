package azienda;

public class DipendenteOrario extends Dipendente{
    private final int ore;
    private final double tariffa;

    public DipendenteOrario(String nome, int ore, double tariffa){
        super("orario", nome);
        this.ore = ore;
        this.tariffa = tariffa;
    }

    @Override
    public double stipendioLordo() {
        return ore * tariffa;
    }

    @Override
    public double stipendioNetto() {
        return ore * tariffa * 0.85;
    }

    @Override
    public DipendenteOrario clone() throws CloneNotSupportedException {
        return (DipendenteOrario) super.clone();
    }
}
