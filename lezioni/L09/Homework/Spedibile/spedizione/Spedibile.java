/*
Spedibile.java (con Pacco.java e Lettera.java): un’interfaccia con la costante TARIFFA AL KG = 2.0, il metodo
peso() (in kg) e il metodo default costoSpedizione() = 3.0 + tariffa × peso. Pacco (destinatario, peso) usa il
costo default; Lettera (destinatario, grammi int) converte in kg e ridefinisce costoSpedizione(): 1.20 fisso.
ProvaSpedizioni: uno Spedibile[] con due pacchi e due lettere; stampa il costo di ciascuno (printf, due
decimali), il totale con un suo metodo static costoTotale(Spedibile[]), quante lettere ci sono (instanceof), la
costante.
*/

package spedizione;

public interface Spedibile {

    double TARIFFA_AL_KG = 2.0;              //in un'interfaccia tutte le costanti sono implicitamente public static final, quindi basta double 

    double peso();                           //Obbligatorio da ridefinire nelle classi

    default double costoSpedizione(){        //Un metodo default in un'interfaccia è facoltativo da ridefinire per le classi
        return 3.0 + TARIFFA_AL_KG * peso();
    }
    
}
