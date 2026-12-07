package app;

import noleggio.Auto;
import noleggio.Furgone;
import noleggio.Targa;
import noleggio.Veicolo;

/** Un esempio dei test che verificano le classi consegnate. */
public class TestNascosto {

    public static void verifica(String nome, boolean ok) {
        if (ok) {
            System.out.println("OK      " + nome);
        } else {
            System.out.println("FALLITO " + nome);
        }
    }

    public static void main(String[] args) {
        int prima = Veicolo.getContatore();
        Targa t1 = new Targa("XY999ZZ", 2024);
        Targa t2 = new Targa(t1);
        double[] ped = { 5.0, 10.0, 2.5 };

        Auto a = new Auto(t1, "Toyota Yaris", 40.0, 5);
        Furgone f = new Furgone(new Targa("AA000BB", 2020), "Iveco Daily", 70.0, ped);

        // Verifica copia difensiva dell'array nel costruttore di Furgone
        ped[0] = 9999.0;

        verifica("Targa toString", t1.toString().equals("XY999ZZ (2024)"));
        verifica("Targa equals (copia)", t1.equals(t2));
        verifica("Targa equals (String non internata)", t1.equals(new Targa(new String("XY999ZZ"), 2020)));
        verifica("Targa hashCode", t1.hashCode() == t2.hashCode());

        verifica("Auto getPosti", a.getPosti() == 5);
        verifica("Auto calcolaCosto", Math.abs(a.calcolaCosto(4) - 160.0) < 1e-6);
        verifica("Auto toString", a.toString().equals("Toyota Yaris [XY999ZZ (2024)]"));
        verifica("Veicolo getTarga copia difensiva", a.getTarga() != t1 && a.getTarga().equals(t1));

        verifica("Furgone numeroPedaggi", f.numeroPedaggi() == 3);
        verifica("Furgone calcolaCosto (copia difensiva)", Math.abs(f.calcolaCosto(2) - 157.5) < 1e-6);

        Auto aCopia = new Auto(new Targa(new String("XY999ZZ"), 2024), "Altra Marca", 10.0, 3);
        verifica("Veicolo equals per targa", a.equals(aCopia));
        verifica("Veicolo hashCode", a.hashCode() == aCopia.hashCode());
        verifica("contatore", Veicolo.getContatore() == prima + 3);
    }
}
