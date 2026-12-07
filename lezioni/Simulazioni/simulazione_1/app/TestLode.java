package app;

import azienda.Dipendente;
import azienda.DipendenteFisso;
import azienda.DipendenteOrario;

/** Un esempio dei test sulla parte facoltativa: Cloneable e clone(). */
public class TestLode {

    public static void verifica(String nome, boolean ok) {
        if (ok) {
            System.out.println("OK      " + nome);
        } else {
            System.out.println("FALLITO " + nome);
        }
    }

    public static boolean vicini(double a, double b) {
        return Math.abs(a - b) < 0.001;
    }

    public static void main(String[] args) throws CloneNotSupportedException {
        DipendenteFisso f1 = new DipendenteFisso("Elena Viola", 2200);
        DipendenteOrario o1 = new DipendenteOrario("Sara Gialli", 100, 18);
        int primaClone = Dipendente.getContatore();

        DipendenteFisso f2 = f1.clone();
        DipendenteOrario o2 = o1.clone();

        verifica("clone fisso: istanza diversa", f1 != f2);
        verifica("clone fisso: stesso nome", f1.getNome().equals(f2.getNome()));
        verifica("clone fisso: stesso lordo",
                vicini(f1.stipendioLordo(), f2.stipendioLordo()));
        verifica("clone orario: istanza diversa", o1 != o2);
        verifica("clone orario: stesso netto",
                vicini(o1.stipendioNetto(), o2.stipendioNetto()));
        verifica("clone non incrementa contatore",
                Dipendente.getContatore() == primaClone);
    }
}
