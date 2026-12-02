package L07.Homework.Borsista;
/*
Borsista.java: estende lo Studente di oggi (copiate Persona e Studente). Importo annuo della borsa, double
positivo; costruttore con quattro parametri; getImportoBorsa(); rataMensile(), l’importo diviso 12;
descrizione() ridefinita. Il programma di prova crea un borsista e chiama su di lui un metodo di Persona, uno di
Studente e uno di Borsista; mette in un Persona[] una persona, uno studente e il borsista e stampa le descrizioni
con stampa(Persona x); infine assegna il borsista a un riferimento Studente e ne stampa la descrizione.
*/
public class Borsista extends Studente{
    private final double importoBorsa;

    public Borsista(String nome, String cognome, String matricola, double importoBorsa){
        super(nome, cognome, matricola);
        this.importoBorsa = importoBorsa;
    }

    public double getImportoBorsa(){
        return importoBorsa;
    }

    public double rataMensile(){
        return importoBorsa/12;
    }

    @Override 
    public String descrizione(){
        return super.descrizione() + " importo borsa: " + importoBorsa;
    }
}
