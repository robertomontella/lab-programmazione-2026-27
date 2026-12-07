package app;

import clinica.Esame;
import clinica.Orario;
import clinica.Prestazione;
import clinica.Visita;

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
        Visita v1 = new Visita("V01", new Orario(9, 0), "Dr. Rossi", 80.0);
        Visita vGuardia = new Visita("V02", new Orario(10, 0), new String("Guardia Medica"), 100.0);
        Esame e2 = new Esame("E01", new Orario(11, 0), "Sangue", new double[]{ 15.0, 25.0 });
        Esame e1 = new Esame("E02", new Orario(12, 0), "ECG", new double[]{ 30.0 });

        Prestazione[] lista = { v1, null, vGuardia, e2, e1 };
        int n = Prestazione.confermaSelezionate(lista);

        verifica("numero confermate == 2", n == 2);
        verifica("v1 confermata", v1.isConfermata());
        verifica("vGuardia NON confermata", !vGuardia.isConfermata());
        verifica("e2 (2 voci) confermato", e2.isConfermata());
        verifica("e1 (1 voce) NON confermato", !e1.isConfermata());
        verifica("gestione array null", Prestazione.confermaSelezionate(null) == 0);
    }
}
