package L10.esercizi.esempi.parcheggio;

/** Sollevata da entra(): parcheggio pieno. */


public class ParcheggioPienoException
        extends Exception {

    public ParcheggioPienoException() {
        super("parcheggio pieno");
    }
}

