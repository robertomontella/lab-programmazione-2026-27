package app;

import negozio.Abbonamento;
import negozio.Articolo;
import negozio.Libro;

/** Un esempio dei test che verificano le classi consegnate. */
public class TestNascosto {

    public static void verifica(String nome, boolean ok) {
        if (ok) {
            System.out.println("OK      " + nome);
        } else {
            System.out.println("FALLITO " + nome);
        }
    }

    /** Vero se i due numeri differiscono per meno di un millesimo. */
    public static boolean vicini(double a, double b) {
        return Math.abs(a - b) < 0.001;
    }

    public static void main(String[] args) {
        int prima = Articolo.getContatore();
        Articolo l1 = new Libro("X1", "Manuale", 100.0, 20);
        Articolo l2 = new Libro("X2", "Guida", 50.0);
        Articolo a1 = new Abbonamento("S1", "Mensile", 10.0, 6);
        Articolo a2 = new Abbonamento("S2", "Annuale", 10.0, 12);

        verifica("IVA costante", vicini(Articolo.IVA, 0.22));
        verifica("Libro con sconto netto", vicini(l1.prezzoNetto(), 80.0));
        verifica("Libro con sconto ivato", vicini(l1.prezzoIvato(), 97.6));
        verifica("Libro senza sconto (overloading)", vicini(l2.prezzoNetto(), 50.0));
        verifica("Abbonamento < 12 mesi", vicini(a1.prezzoNetto(), 60.0));
        verifica("Abbonamento >= 12 mesi (sconto 10%)", vicini(a2.prezzoNetto(), 108.0));
        verifica("getCodice", l1.getCodice().equals("X1"));
        verifica("getDescrizione", l2.getDescrizione().equals("Guida"));
        verifica("toString", a1.toString().equals("S1 - Mensile"));
        verifica("contatore", Articolo.getContatore() == prima + 4);
    }
}
