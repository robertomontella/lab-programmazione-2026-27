package clinica;

public class Visita extends Prestazione{
    private String medico;
    private double tariffaBase;

    public Visita(String codice, Orario orario, String medico, Double tariffaBase){
        super(codice, orario);
        this.medico = medico;
        this.tariffaBase = tariffaBase;
    }

    public String getMedico() {
        return medico;
    }

    @Override
    public double costoFinale() {
        return tariffaBase;
    }

    @Override
    public String descrizione() {
        return getCodice() + " - Visita con " + medico + " alle " + getOrario();
    }
}
