package app;

import clinica.Esame;
import clinica.Orario;
import clinica.Prestazione;
import clinica.Visita;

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
        int prima = Prestazione.getContatore();
        Orario o1 = new Orario(8, 5);
        Orario o2 = new Orario(o1);
        double[] voci = { 20.0, 30.0 };

        Visita v = new Visita("V10", o1, "Dr.ssa Verdi", 90.0);
        Esame e = new Esame("E10", new Orario(10, 45), "RX", voci);

        // Verifica copia difensiva dell'array nel costruttore di Esame
        voci[0] = 9999.0;

        verifica("Orario toString", o1.toString().equals("08:05"));
        verifica("Orario equals", o1.equals(o2));
        verifica("Orario hashCode", o1.hashCode() == o2.hashCode());

        verifica("Visita iniziale non confermata", !v.isConfermata());
        v.conferma();
        verifica("Visita dopo conferma", v.isConfermata());
        verifica("Visita costoFinale", Math.abs(v.costoFinale() - 90.0) < 1e-6);
        verifica("Visita toString", v.toString().equals("V10 - Visita con Dr.ssa Verdi alle 08:05"));
        verifica("Prestazione getOrario copia difensiva", v.getOrario() != o1 && v.getOrario().equals(o1));

        verifica("Esame numeroVoci", e.numeroVoci() == 2);
        verifica("Esame costoFinale (copia difensiva)", Math.abs(e.costoFinale() - 50.0) < 1e-6);
        verifica("Esame toString", e.toString().equals("E10 - Esame RX (2 voci) alle 10:45"));

        Visita vCopia = new Visita(new String("V10"), new Orario(12, 0), "Altro", 10.0);
        verifica("Prestazione equals per codice", v.equals(vCopia));
        verifica("Prestazione hashCode", v.hashCode() == vCopia.hashCode());
        verifica("contatore", Prestazione.getContatore() == prima + 3);
    }
}
