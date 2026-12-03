/*
Spedibile.java (con Pacco.java e Lettera.java): un’interfaccia con la costante TARIFFA AL KG = 2.0, il metodo
peso() (in kg) e il metodo default costoSpedizione() = 3.0 + tariffa × peso. Pacco (destinatario, peso) usa il
costo default; Lettera (destinatario, grammi int) converte in kg e ridefinisce costoSpedizione(): 1.20 fisso.
ProvaSpedizioni: uno Spedibile[] con due pacchi e due lettere; stampa il costo di ciascuno (printf, due
decimali), il totale con un suo metodo static costoTotale(Spedibile[]), quante lettere ci sono (instanceof), la
costante.
*/

package app;

import spedizione.Pacco;
import spedizione.Lettera;
import spedizione.Spedibile;


public class ProvaSpedizioni {

    public static double costoTotale(Spedibile[] s){
        double costototale=0;
        for(Spedibile i : s){
            costototale += i.costoSpedizione();
        }
        return costototale;
    }

    public static void main(String[] args) {
    Spedibile[] s =  new Spedibile[4];
    s[0] = new Pacco("pacco1", 50.2); 
    s[1] = new Pacco("pacco2", 2.23);
    s[2] = new Lettera("lettera1", 200);
    s[3] = new Lettera("lettera2", 30);

    int lettere = 0;
    for (int i = 0; i < s.length; i++) {
        System.out.printf("Costo spedizione %d: %.2f%n", i + 1, s[i].costoSpedizione());
        if (s[i] instanceof Lettera) {
            lettere++;
        }
    }

    System.out.println("Numero lettere: " + lettere);
    System.out.printf("Costo totale: %.2f%n", costoTotale(s));
    System.out.printf("Tariffa al kg: %.2f%n", Spedibile.TARIFFA_AL_KG);
    }
}

