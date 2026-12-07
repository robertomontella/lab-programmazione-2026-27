package app;

import noleggio.Auto;
import noleggio.Furgone;
import noleggio.Targa;
import noleggio.Veicolo;

/** Test sulla parte facoltativa: instanceof e downcasting sicuro. */
public class TestLode {

    public static void verifica(String nome, boolean ok) {
        if (ok) {
            System.out.println("OK      " + nome);
        } else {
            System.out.println("FALLITO " + nome);
        }
    }

    public static void main(String[] args) {
        Auto a5 = new Auto(new Targa("AA111AA", 2022), "Panda", 35.0, 5);
        Auto a2 = new Auto(new Targa("BB222BB", 2023), "Smart", 30.0, 2);
        Furgone f = new Furgone(new Targa("CC333CC", 2021), "Transit", 60.0, new double[]{ 10.0 });

        Veicolo[] flotta = { a5, null, a2, f };
        double tot = Veicolo.totaleAutoConPosti(flotta, 3, 4);

        verifica("totaleAutoConPosti >= 4 (3g)", Math.abs(tot - 105.0) < 1e-6);
        verifica("gestione array null", Math.abs(Veicolo.totaleAutoConPosti(null, 3, 4)) < 1e-6);
    }
}
