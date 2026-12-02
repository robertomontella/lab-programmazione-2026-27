package L08.Homework.Anagrafe;
/*
Anagrafe.java: copiate Persona e Studente (versione 4) in homework/. Anagrafe tiene un Persona[], con la
capienza data al costruttore, e quante persone contiene (aggregazione: le persone nascono fuori).
aggiungi(Persona p): false se `e piena o se c’`e gi`a una persona uguale a p; contiene(Persona p), con equals;
quantiStudenti(), con instanceof; toString() con una persona per riga. ProvaAnagrafe aggiunge una persona,
uno studente, una persona uguale alla prima (rifiutata) e uno studente con il nome e il cognome della prima
(accettato: perch´e?); stampa un contiene, il numero di persone, gli studenti e l’anagrafe.
*/
public class ProvaAnagrafe {
    public static void main(String[] args) {
    Anagrafe a = new Anagrafe(4);

    Persona p1 = new Persona("il", "Mammelliere");
    Studente s1 = new Studente("il","Mammelliere", "sdasdfe");
    Persona p2 = new Persona("il", "Mammelliere");
    Studente s2 = new Studente("wdf", "dfd", "dfsdfgeg");
    
    System.out.println(a.aggiungi(p1));             
    System.out.println(a.aggiungi(s1));          
    System.out.println(a.aggiungi(p2));       
    System.out.println(a.aggiungi(s2));  

    System.out.println(a.contiene(p2));
    System.out.println("Numero di studenti: " + a.quantiStudenti());
    System.out.println("Numero di persone: " + a.quanti());
    System.out.println(a);

    }
}
