package app;

import media.Brano;
import media.Contenuto;
import media.Podcast;

/** Un esempio dei test sulla parte facoltativa: instanceof e downcasting. */
public class TestLode {

    public static void verifica(String nome, boolean ok) {
        if (ok) {
            System.out.println("OK      " + nome);
        } else {
            System.out.println("FALLITO " + nome);
        }
    }

    public static void main(String[] args) {
        Brano b1 = new Brano("Brano A", "Artista", 200);
        Brano bAnon = new Brano("Brano B", "Anonimo", 150);
        Podcast p = new Podcast("Serie", "Autore", new int[]{ 100, 200, 300 });

        Contenuto[] v = { b1, null, bAnon, p };
        Contenuto.bonusRiproduzioni(v);

        verifica("brano non anonimo: +1 riproduzione", b1.getRiproduzioni() == 1);
        verifica("brano anonimo: +0 riproduzioni", bAnon.getRiproduzioni() == 0);
        verifica("podcast 3 episodi: +3 riproduzioni", p.getRiproduzioni() == 3);

        Contenuto.bonusRiproduzioni(null);
        verifica("gestione array null", true);
    }
}
