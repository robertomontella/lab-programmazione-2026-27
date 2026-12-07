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

class Scorta {
    private final Articolo articolo;
    private int quantità;

    Scorta(Articolo articolo, int quantità){
        this.articolo = articolo;
        this.quantità = quantità;
    }

    Articolo getArticolo(){
        return articolo;
    }

    int getQuantità(){
        return quantità;
    }


    void aggiungi(int n){
        quantità += n;
    }

    boolean togli(int n){
        if(n <= quantità){
            quantità -= n;
            return true;
        }else {
            return false;
        }
    }

    double valore(){
        return articolo.prezzo * quantità;
    }

    @Override 
    public String toString() {
        return articolo + ": " + quantità + " disponibili";
    }
}
