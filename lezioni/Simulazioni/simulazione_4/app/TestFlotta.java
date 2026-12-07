package app;

import noleggio.Auto;
import noleggio.Furgone;
import noleggio.Targa;
import noleggio.Veicolo;

/** Programma di prova, fornito con il testo: non va modificato. */
public class TestFlotta {

    public static double totaleFlotta(Veicolo[] v, int giorni) {
        double somma = 0;
        for (Veicolo x : v) {
            somma += x.calcolaCosto(giorni);
        }
        return somma;
    }

    public static void main(String[] args) {
        Targa t1 = new Targa("AB123CD", 2022);
        double[] ped = { 12.5, 8.0 };
        Veicolo[] flotta = {
            new Auto(t1, "Fiat Panda", 35.0, 5),
            new Furgone(new Targa("EF456GH", 2021), "Ford Transit", 60.0, ped),
            new Auto(new Targa("IJ789KL", 2023), "Smart", 30.0, 2)
        };
        ped[0] = 999.0;

        for (Veicolo v : flotta) {
            System.out.printf("%s - costo 3g: %.2f%n", v, v.calcolaCosto(3));
        }
        System.out.printf("totale (3g): %.2f%n", totaleFlotta(flotta, 3));
        System.out.println("veicoli creati: " + Veicolo.getContatore());
    }
}
