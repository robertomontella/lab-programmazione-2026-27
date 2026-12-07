package app;

import clinica.Esame;
import clinica.Orario;
import clinica.Prestazione;
import clinica.Visita;

/** Programma di prova, fornito con il testo: non va modificato. */
public class TestClinica {

    public static void main(String[] args) {
        double[] voci = { 15.0, 25.0, 10.0 };
        Prestazione[] lista = {
            new Visita("V01", new Orario(9, 30), "Dr. Rossi", 80.0),
            new Esame("E01", new Orario(11, 5), "Sangue", voci),
            new Visita("V02", new Orario(15, 0), "Guardia Medica", 100.0)
        };
        voci[0] = 500.0;

        double tot = 0;
        for (Prestazione p : lista) {
            System.out.printf("%s -> %.2f%n", p, p.costoFinale());
            tot += p.costoFinale();
        }
        System.out.printf("totale: %.2f%n", tot);
        System.out.println("prestazioni create: " + Prestazione.getContatore());
    }
}
