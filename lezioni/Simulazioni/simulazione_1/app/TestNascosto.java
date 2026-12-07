package app;

import azienda.Dipendente;
import azienda.DipendenteFisso;
import azienda.DipendenteOrario;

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
        int prima = Dipendente.getContatore();
        Dipendente f = new DipendenteFisso("Giulia Neri", 1000);
        Dipendente o = new DipendenteOrario("Paolo Blu", 80, 20);
        verifica("lordo DipendenteFisso",
                vicini(f.stipendioLordo(), 1000));
        verifica("netto DipendenteFisso",
                vicini(f.stipendioNetto(), 780));
        verifica("lordo DipendenteOrario",
                vicini(o.stipendioLordo(), 1600));
        verifica("netto DipendenteOrario",
                vicini(o.stipendioNetto(), 1360));
        verifica("getTipo fisso", f.getTipo().equals("fisso"));
        verifica("getNome orario", o.getNome().equals("Paolo Blu"));
        verifica("toString",
                f.toString().equals("dipendente fisso: Giulia Neri"));
        verifica("contatore",
                Dipendente.getContatore() == prima + 2);
    }
}
