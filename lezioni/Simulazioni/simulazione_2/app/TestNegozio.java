package app;

import negozio.Abbonamento;
import negozio.Articolo;
import negozio.Libro;
import negozio.Prezzabile;

/** Programma di prova, fornito con il testo: non va modificato. */
public class TestNegozio {

    public static double totaleIvato(Prezzabile[] v) {
        double somma = 0;
        for (Prezzabile p : v) {
            somma += p.prezzoIvato();
        }
        return somma;
    }

    public static void main(String[] args) {
        Prezzabile[] carrello = {
            new Libro("L01", "Java OOP", 40.0, 10),
            new Libro("L02", "Algoritmi", 50.0),
            new Abbonamento("A01", "Streaming HD", 10.0, 12)
        };
        for (Prezzabile p : carrello) {
            System.out.printf(
                    "%s: netto %.2f, ivato %.2f%n",
                    p, p.prezzoNetto(), p.prezzoIvato());
        }
        System.out.printf("totale ivato: %.2f%n",
                totaleIvato(carrello));
        System.out.println("articoli creati: "
                + Articolo.getContatore());
    }
}
