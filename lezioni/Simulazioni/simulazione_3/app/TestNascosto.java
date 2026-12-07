package app;

import media.Brano;
import media.Contenuto;
import media.Podcast;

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
        int prima = Contenuto.getContatore();
        int[] ep = { 120, 180 };
        Brano b = new Brano("Intro", "Anonimo", 65);
        Podcast p = new Podcast("Storia", "Lucia", ep);

        // Verifica copia difensiva dell'array nel costruttore di Podcast
        ep[0] = 9999;

        verifica("durata Brano", b.durataSecondi() == 65);
        verifica("formatoDurata Brano", b.formatoDurata().equals("01:05"));
        verifica("toString Brano", b.toString().equals("Intro (01:05)"));
        verifica("getArtista", b.getArtista().equals("Anonimo"));

        verifica("numeroEpisodi Podcast", p.numeroEpisodi() == 2);
        verifica("durata Podcast (copia difensiva)", p.durataSecondi() == 300);
        verifica("formatoDurata Podcast", p.formatoDurata().equals("05:00"));
        verifica("getAutore", p.getAutore().equals("Lucia"));

        verifica("riproduzioni iniziali", b.getRiproduzioni() == 0);
        b.riproduci();
        b.riproduci();
        verifica("riproduci incrementa", b.getRiproduzioni() == 2);
        verifica("getTitolo", p.getTitolo().equals("Storia"));
        verifica("contatore", Contenuto.getContatore() == prima + 2);
    }
}
