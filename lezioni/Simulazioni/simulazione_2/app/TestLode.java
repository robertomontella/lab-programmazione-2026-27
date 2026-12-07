package app;

import negozio.Abbonamento;
import negozio.Libro;
import negozio.Prezzabile;

/** Un esempio dei test sulla parte facoltativa: metodi default e static nell'interfaccia. */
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

    public static void main(String[] args) {
        Prezzabile l = new Libro("L1", "Romanzo", 100.0);           // ivato 122.00
        Prezzabile a = new Abbonamento("A1", "Cloud", 10.0, 6);      // ivato 73.20
        Prezzabile a2 = new Abbonamento("A2", "Cloud Pro", 20.0, 6); // ivato 146.40

        verifica("prezzoScontato default (Libro 10%)",
                vicini(l.prezzoScontato(10), 122.0 * 0.90));
        verifica("prezzoScontato override (Abbonamento 30% -> max 20%)",
                vicini(a.prezzoScontato(30), 73.20 * 0.80));
        verifica("prezzoScontato override (Abbonamento 10%)",
                vicini(a.prezzoScontato(10), 73.20 * 0.90));

        Prezzabile[] v = { l, null, a, a2 };
        verifica("piuEconomico su array con null",
                Prezzabile.piuEconomico(v) == a);
        verifica("piuEconomico su array vuoto",
                Prezzabile.piuEconomico(new Prezzabile[0]) == null);
        verifica("piuEconomico su null",
                Prezzabile.piuEconomico(null) == null);
    }
}
