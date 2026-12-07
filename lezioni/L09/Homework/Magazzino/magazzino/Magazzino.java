package magazzino;

/*
Magazzino.java (package magazzino, con Articolo.java e Scorta.java): Articolo `e public e immutabile
(codice, nome, prezzo; toString; equals e hashCode sul solo codice). Scorta `e senza public, come il costruttore e
i metodi (tranne toString); variabili private: un articolo e la quantit`a; aggiungi(int n), togli(int n) (false
se i pezzi non bastano), valore(). Magazzino `e public: uno Scorta[] con la capienza data al costruttore;
carica(Articolo a, int n) aggiunge alla scorta di a se c’`e (cercata con equals), altrimenti la crea (false se non
c’`e posto); scarica(Articolo a, int n); disponibili(Articolo a); valoreTotale(); toString.
app.ProvaMagazzino carica due articoli, ricarica il primo con un Articolo nuovo con lo stesso codice, scarica pi`u
del disponibile e poi meno, stampa disponibilit`a, valore e magazzino; prova new magazzino.Scorta(...): leggete
l’errore, poi commentate la riga 
*/

public class Magazzino {
    private final Scorta[] scorte;
    private int numScorte;
    
    public Magazzino(int capienza){
        this.scorte = new Scorta[capienza];
    }

    public boolean carica(Articolo a, int n){
        if(a.equals(n)){
            
        }
    }
}
