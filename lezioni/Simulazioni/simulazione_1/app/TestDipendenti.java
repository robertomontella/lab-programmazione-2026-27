package app;

import azienda.Dipendente;
import azienda.DipendenteFisso;
import azienda.DipendenteOrario;
import azienda.Retribuibile;

/** Programma di prova, fornito con il testo: non va modificato. */
public class TestDipendenti {

    public static double totaleLordo(Retribuibile[] v) {
        double somma = 0;
        for (Retribuibile r : v) {
            somma += r.stipendioLordo();
        }
        return somma;
    }

    public static void main(String[] args) {
        Retribuibile[] staff = {
            new DipendenteFisso("Anna Rossi", 2000),
            new DipendenteOrario("Luca Bianchi", 120, 15.5),
            new DipendenteFisso("Marco Verdi", 2500)
        };
        for (Retribuibile r : staff) {
            System.out.printf(
                    "%s -> lordo %.2f, netto %.2f%n",
                    r, r.stipendioLordo(), r.stipendioNetto());
        }
        System.out.printf("totale lordo: %.2f%n",
                totaleLordo(staff));
        System.out.println("dipendenti creati: "
                + Dipendente.getContatore());
    }
}
