package L07.Homework.ContoRisparmio;
/*
ContoRisparmio.java: estende il ContoBancario della lezione 6 (copiatelo). Ha un tasso annuo in percentuale e la
costante di classe SALDO MINIMO, 100. Costruttore ContoRisparmio(String intestatario, double primo,
double tasso); getTasso(); preleva ridefinito: false anche se il prelievo porterebbe il saldo sotto SALDO MINIMO,
altrimenti come in ContoBancario; aggiungiInteressi() versa gli interessi di un anno (saldo per tasso diviso 100).
Il programma di prova mette in un ContoBancario[] un conto normale e uno di risparmio, entrambi con 500; chiede
a ciascuno un prelievo di 450 e poi uno di 300, stampando risultati e saldi; aggiunge gli interessi al conto di
risparmio; prova un trasferimento per verso.
*/
public class ContoBancario {

    private String intestatario;
    private double saldo;
    private int movimenti;   // operazioni riuscite

    /** Un conto vuoto. */
    public ContoBancario(String intestatario) {
        this.intestatario = intestatario;
        saldo = 0;
        movimenti = 0;
    }

    /** Un conto aperto con un primo versamento. */
    public ContoBancario(String intestatario,
                         double primo) {
        this(intestatario);
        versa(primo);
    }

    public String getIntestatario() {
        return intestatario;
    }

    public double getSaldo() {
        return saldo;
    }

    public int getMovimenti() {
        return movimenti;
    }

    /** false se l'importo non e` positivo. */
    public boolean versa(double importo) {
        if (importo <= 0) {
            return false;
        }
        saldo += importo;
        movimenti++;
        return true;
    }

    /** false se l'importo non e` positivo
     *  o supera il saldo. */
    public boolean preleva(double importo) {
        if (importo <= 0 || importo > saldo) {
            return false;
        }
        saldo -= importo;
        movimenti++;
        return true;
    }

    /** false se altro e` questo stesso conto
     *  o se il prelievo fallisce. */
    public boolean trasferisci(ContoBancario altro,
                               double importo) {
        if (altro == this || !preleva(importo)) {
            return false;
        }
        altro.versa(importo);
        return true;
    }
}
