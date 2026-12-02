package L08.Homework.Anagrafe;


/*
Anagrafe.java: copiate Persona e Studente (versione 4) in homework/. Anagrafe tiene un Persona[], con la
capienza data al costruttore, e quante persone contiene (aggregazione: le persone nascono fuori).
aggiungi(Persona p): false se `e piena o se c’`e gi`a una persona uguale a p; contiene(Persona p), con equals;
quantiStudenti(), con instanceof; toString() con una persona per riga. ProvaAnagrafe aggiunge una persona,
uno studente, una persona uguale alla prima (rifiutata) e uno studente con il nome e il cognome della prima
(accettato: perch´e?); stampa un contiene, il numero di persone, gli studenti e l’anagrafe.
*/
public class Anagrafe {
    private Persona[] persone;
    private int numeroPersone;

    public Anagrafe(int capienza){
        persone = new Persona[capienza];
        numeroPersone = 0;
    }

    public boolean aggiungi(Persona p){
        if(numeroPersone == persone.length){
            return false;
        }
        if(contiene(p)){
            return false;
        } else {
        persone[numeroPersone] = p;
        numeroPersone++;
        return true;
        }
    }

    public boolean contiene(Persona p){
        for(int i = 0 ; i < numeroPersone ; i++){
            if(persone[i].equals(p)){
                return true;
            }
        }
        return false;
    }

    public int quantiStudenti(){
        int studenti=0;
        for(int i = 0; i < numeroPersone; i++){
            if(persone[i] instanceof Studente){
                studenti++;
            }
        }
        return studenti;
    }

    public int quanti() {
    return numeroPersone;
    }

    @Override 
    public String toString(){
        String ris = "";
        for(int i = 0; i < numeroPersone; i++){
            ris += persone[i] + "\n";
        }
        return ris;
    }  
}

