/*
Spedibile.java (con Pacco.java e Lettera.java): un’interfaccia con la costante TARIFFA AL KG = 2.0, il metodo
peso() (in kg) e il metodo default costoSpedizione() = 3.0 + tariffa × peso. Pacco (destinatario, peso) usa il
costo default; Lettera (destinatario, grammi int) converte in kg e ridefinisce costoSpedizione(): 1.20 fisso.
ProvaSpedizioni: uno Spedibile[] con due pacchi e due lettere; stampa il costo di ciascuno (printf, due
decimali), il totale con un suo metodo static costoTotale(Spedibile[]), quante lettere ci sono (instanceof), la
costante.
*/

package spedizione;
public class Lettera implements Spedibile{
    private final String destinatario;
    private final int grammi;

    public Lettera(String destinatario, int grammi){
        this.destinatario = destinatario;
        this.grammi = grammi;
    }

    @Override 
    public double peso(){
        return grammi / 1000.0;
    }

    @Override
    public double costoSpedizione(){
        return 1.20;
    }
}
