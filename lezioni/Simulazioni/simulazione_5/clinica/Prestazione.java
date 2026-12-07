package clinica;

import java.util.Objects;

public abstract class Prestazione implements Fatturabile{
    private final String codice;
    private Orario orario;
    private boolean confermata;
    private static int contatore;

    public Prestazione(String codice, Orario orario){
        this.codice = codice;
        this.orario = new Orario(orario);
        confermata = false;
        contatore++;
    }

    public static int getContatore() {
        return contatore;
    }

    public String getCodice() {
        return codice;
    }

    public Orario getOrario() {
        return new Orario(orario);
    }

    public boolean isConfermata() {
        return confermata;
    }

    @Override
    public void conferma() {
       confermata = true; 
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj){
            return true;
        }
        if(obj == null){
            return false;
        }
        if(getClass() != obj.getClass()){
            return false;
        }
        Prestazione p = (Prestazione)obj;
        return p.codice.equals(codice);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codice);
    }

    @Override
    public String toString() {
        return descrizione();
    }

    public static int confermaSelezionate(Prestazione[] v){
        if(v == null){
            return 0;
        }
        int conteggio = 0;
        for(int i = 0; i<v.length; i++){
            if(v[i] instanceof Visita){
                Visita visita = (Visita)v[i];
                if(!(visita.getMedico().equals("Guardia Medica"))){
                    visita.conferma();
                    conteggio++;
                }
            }
            if(v[i] instanceof Esame){
                Esame esame = (Esame)v[i];
                if(esame.numeroVoci() >= 2){
                    esame.conferma();
                    conteggio++;
                }
            }
        }
        return conteggio;
    }

}
