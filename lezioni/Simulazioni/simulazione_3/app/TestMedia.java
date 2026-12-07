package app;

import media.Brano;
import media.Contenuto;
import media.Podcast;
import media.Riproducibile;

/** Programma di prova, fornito con il testo: non va modificato. */
public class TestMedia {

    public static int durataTotale(Riproducibile[] v) {
        int somma = 0;
        for (Riproducibile r : v) {
            somma += r.durataSecondi();
        }
        return somma;
    }

    public static void main(String[] args) {
        Riproducibile[] playlist = {
            new Brano("Time", "Pink Floyd", 413),
            new Podcast("Tech Talk", "Marco Neri", new int[]{ 600, 750, 450 }),
            new Brano("Africa", "Toto", 295)
        };
        playlist[0].riproduci();
        playlist[0].riproduci();
        playlist[1].riproduci();
        for (Riproducibile r : playlist) {
            System.out.printf(
                    "%s - durata %d s%n",
                    r, r.durataSecondi());
        }
        System.out.println("durata totale (s): "
                + durataTotale(playlist));
        System.out.println("contenuti creati: "
                + Contenuto.getContatore());
    }
}
